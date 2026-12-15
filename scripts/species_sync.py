#!/usr/bin/env python3
# Copyright © 2026 Museum für Naturkunde Berlin.
# This code is licensed under MIT license (see LICENSE.txt for details)
"""
Synchronisiert die Artdaten zwischen SpeciesList.kt und einer Excel-Tabelle.

  push <datei.xlsx>   SpeciesList.kt ist gültig  -> Excel-Tabelle erzeugen
  pull <datei.xlsx>   Excel-Tabelle ist gültig   -> SpeciesList.kt erzeugen

Aufruf über scripts/species-sync (legt beim ersten Mal ein venv mit openpyxl an).
"""

import argparse
import re
import sys
from dataclasses import dataclass, field
from pathlib import Path

from openpyxl import Workbook, load_workbook
from openpyxl.styles import Alignment as XlAlignment, Font
from openpyxl.worksheet.datavalidation import DataValidation
from openpyxl.worksheet.table import Table, TableStyleInfo

ROOT = Path(__file__).resolve().parent.parent
SPECIES_LIST = ROOT / "app/src/main/java/berlin/mfn/naturblick/leicht/data/SpeciesList.kt"
RES_DIR = ROOT / "app/src/main/res"
ASSETS_DIR = ROOT / "app/src/main/assets"

GENDERS = {"MASCULINE": "der", "FEMININE": "die", "NEUTRUM": "das"}
SEASONS = {"SPRING": "Frühling", "SUMMER": "Sommer", "AUTUMN": "Herbst", "WINTER": "Winter"}
ALIGNMENTS = ["TopStart", "TopCenter", "TopEnd", "CenterStart", "Center", "CenterEnd",
              "BottomStart", "BottomCenter", "BottomEnd"]
TYPE_DESCRIPTION = "Beschreibung"
TYPE_TIP = "Tipp"
YES, NO = "ja", "nein"


# ---------------------------------------------------------------------------
# Datenmodell
# ---------------------------------------------------------------------------

@dataclass
class Image:
    file: str
    author: str
    url: str
    license: str
    author_url: str | None = None
    caption: str | None = None
    alignment: str = ""  # "" = Center, Name aus ALIGNMENTS oder "x, y"


@dataclass
class Audio:
    name: str
    license: str
    author: str
    caption: str


def slug(name):
    """Dateiname aus dem Artnamen: Kleinbuchstaben, ä→ae usw., nur a-z und 0-9."""
    name = name.lower()
    for umlaut, replacement in (("ä", "ae"), ("ö", "oe"), ("ü", "ue"), ("ß", "ss")):
        name = name.replace(umlaut, replacement)
    return re.sub(r"[^a-z0-9]", "", name)


@dataclass
class Species:
    id: int
    name: str
    gender: str  # Kotlin-Enum-Name
    season: str  # Kotlin-Enum-Name
    difficult: bool
    description: list[str] = field(default_factory=list)  # **fett** als Markdown
    tips: list[str] = field(default_factory=list)
    images: list[Image] = field(default_factory=list)
    audio: Audio | None = None

    @property
    def image_sq(self):
        return f"{slug(self.name)}_sq"

    @property
    def audio_file(self):
        return f"{slug(self.name)}.mp3"


class DataError(Exception):
    pass


# ---------------------------------------------------------------------------
# Kotlin einlesen (kleiner Parser für den Ausdruck "val speciesList = ...")
# ---------------------------------------------------------------------------

TOKEN_RE = re.compile(r'''
    (?P<ws>\s+|//[^\n]*|/\*.*?\*/)
  | (?P<str>"(?:\\.|[^"\\])*")
  | (?P<num>\d+(?:\.\d+)?f?)
  | (?P<id>[A-Za-z_][A-Za-z0-9_]*)
  | (?P<op>[(){},.=\-])
''', re.S | re.X)


def tokenize(src):
    pos, tokens = 0, []
    while pos < len(src):
        m = TOKEN_RE.match(src, pos)
        if not m:
            line = src.count("\n", 0, pos) + 1
            raise DataError(f"SpeciesList.kt Zeile {line}: unerwartetes Zeichen {src[pos]!r}")
        kind = m.lastgroup
        if kind != "ws":
            tokens.append((kind, m.group(), src.count("\n", 0, pos) + 1))
        pos = m.end()
    tokens.append(("eof", "", -1))
    return tokens


def unescape_kotlin(lit, line):
    body = lit[1:-1]
    if re.search(r'(?<!\\)\$[{A-Za-z_]', body):
        raise DataError(f"SpeciesList.kt Zeile {line}: String-Templates ($...) werden nicht unterstützt")
    return re.sub(r'\\(.)', lambda m: {"n": "\n", "t": "\t"}.get(m.group(1), m.group(1)), body)


@dataclass
class Call:
    name: str
    args: list  # (name | None, expr)
    block: list | None = None
    line: int = 0


@dataclass
class Ref:
    name: str  # z. B. "R.drawable.ameise_1", "Gender.FEMININE", "null"


@dataclass
class Member:
    target: object
    name: str
    args: list | None = None
    block: list | None = None


class Parser:
    def __init__(self, tokens):
        self.t, self.i = tokens, 0

    def peek(self, offset=0):
        return self.t[self.i + offset]

    def take(self, value=None):
        tok = self.t[self.i]
        if value is not None and tok[1] != value:
            raise DataError(f"SpeciesList.kt Zeile {tok[2]}: erwartet {value!r}, gefunden {tok[1]!r}")
        self.i += 1
        return tok

    def args(self):
        self.take("(")
        result = []
        while self.peek()[1] != ")":
            name = None
            if self.peek()[0] == "id" and self.peek(1)[1] == "=":
                name = self.take()[1]
                self.take("=")
            result.append((name, self.expr()))
            if self.peek()[1] == ",":
                self.take(",")
        self.take(")")
        return result

    def block(self):
        self.take("{")
        stmts = []
        while self.peek()[1] != "}":
            stmts.append(self.expr())
        self.take("}")
        return stmts

    def primary(self):
        kind, value, line = self.peek()
        if kind == "str":
            self.take()
            return unescape_kotlin(value, line)
        if value == "-" or kind == "num":
            sign = self.take()[1] if value == "-" else ""
            return float((sign + self.take()[1]).rstrip("f"))
        if kind == "id":
            self.take()
            if self.peek()[1] in ("(", "{"):
                args = self.args() if self.peek()[1] == "(" else []
                blk = self.block() if self.peek()[1] == "{" else None
                return Call(value, args, blk, line)
            return Ref(value)
        raise DataError(f"SpeciesList.kt Zeile {line}: unerwartetes {value!r}")

    def expr(self):
        node = self.primary()
        while self.peek()[1] == ".":
            self.take(".")
            name = self.take()[1]
            if isinstance(node, Ref) and self.peek()[1] not in ("(", "{"):
                node = Ref(f"{node.name}.{name}")
                continue
            args = self.args() if self.peek()[1] == "(" else None
            blk = self.block() if self.peek()[1] == "{" else None
            node = Member(node, name, args, blk)
        return node


def bind(call, params):
    """Positionelle und benannte Argumente einem dict zuordnen."""
    result = {}
    for idx, (name, value) in enumerate(call.args):
        key = name or params[idx]
        if key not in params:
            raise DataError(f"SpeciesList.kt Zeile {call.line}: unbekanntes Argument {key!r} in {call.name}")
        result[key] = value
    return result


def as_str(node, what):
    if isinstance(node, str):
        return node
    if isinstance(node, Member) and node.name == "toUri" and isinstance(node.target, str):
        return node.target
    if isinstance(node, Ref) and node.name == "null":
        return None
    raise DataError(f"{what}: Text erwartet, gefunden {node!r}")


def as_drawable(node, what):
    if isinstance(node, Ref) and node.name.startswith("R.drawable."):
        return node.name.removeprefix("R.drawable.")
    raise DataError(f"{what}: R.drawable.… erwartet, gefunden {node!r}")


def as_list(node, what):
    if isinstance(node, Call) and node.name in ("listOf", "emptyList"):
        return [value for _, value in node.args]
    raise DataError(f"{what}: listOf(...) erwartet")


def as_enum(node, enum, what):
    if isinstance(node, Ref) and node.name.startswith(enum + "."):
        return node.name.split(".", 1)[1]
    raise DataError(f"{what}: {enum}.… erwartet")


def description_to_md(node, what):
    if isinstance(node, Call) and node.name in ("text", "md") and len(node.args) == 1:
        return as_str(node.args[0][1], what)
    if isinstance(node, Call) and node.name == "bas" and node.block is not None:
        parts = []
        for stmt in node.block:
            if not isinstance(stmt, Call):
                raise DataError(f"{what}: unerwartete Anweisung in bas {{ }}")
            vals = [as_str(v, what) for _, v in stmt.args]
            if stmt.name in ("append", "appendLine"):
                parts.append(vals[0] if vals else "")
            elif stmt.name == "boldAppend":
                parts.append(f"**{vals[0]}**")
            elif stmt.name == "appendLineWithBold":
                parts.append(f"{vals[0]} **{vals[1]}** {vals[2]}")
            else:
                raise DataError(f"{what}: {stmt.name}() in bas {{ }} wird nicht unterstützt")
        return "".join(parts)
    raise DataError(f"{what}: text(...), md(...) oder bas {{ ... }} erwartet")


def alignment_to_str(node, what):
    if isinstance(node, Ref) and node.name.startswith("Alignment."):
        name = node.name.removeprefix("Alignment.")
        return "" if name == "Center" else name
    if isinstance(node, Call) and node.name == "BiasAlignment":
        x, y = (v for _, v in node.args)
        return f"{fmt_float(x)}, {fmt_float(y)}"
    raise DataError(f"{what}: Alignment.… oder BiasAlignment(x, y) erwartet")


def fmt_float(v):
    return f"{v:g}"


def read_kotlin(path=SPECIES_LIST):
    src = path.read_text(encoding="utf-8")
    start = src.find("val speciesList")
    if start < 0:
        raise DataError("SpeciesList.kt: 'val speciesList' nicht gefunden")
    tokens = tokenize(src[start:])
    p = Parser(tokens)
    p.take("val"), p.take("speciesList"), p.take("=")
    root = p.expr()
    if isinstance(root, Member) and root.name == "sortedBy":
        root = root.target
    species = []
    for node in as_list(root, "speciesList"):
        a = bind(node, ["id", "name", "gender", "description", "tip", "imageResourceIdSq",
                        "images", "audioAsset", "season", "isDifficult"])
        name = as_str(a["name"], "name")
        what = f"Art {name!r}"
        s = Species(
            id=int(a["id"]),
            name=name,
            gender=as_enum(a["gender"], "Gender", what),
            season=as_enum(a["season"], "Season", what),
            difficult=isinstance(a.get("isDifficult"), Ref) and a["isDifficult"].name == "true",
            description=[description_to_md(d, what) for d in as_list(a["description"], what)],
            tips=[as_str(t, what) for t in as_list(a["tip"], what)],
        )
        image_sq = as_drawable(a["imageResourceIdSq"], what)
        if image_sq != s.image_sq:
            raise DataError(f"{what}: quadratisches Bild muss R.drawable.{s.image_sq} heißen, ist R.drawable.{image_sq}")
        for img in as_list(a["images"], what):
            b = bind(img, ["resourceId", "license", "author", "url", "authorUrl", "caption", "alignment"])
            s.images.append(Image(
                file=as_drawable(b["resourceId"], what),
                author=as_str(b["author"], what),
                url=as_str(b["url"], what),
                license=as_str(b["license"], what),
                author_url=as_str(b["authorUrl"], what) if "authorUrl" in b else None,
                caption=as_str(b["caption"], what) if "caption" in b else None,
                alignment=alignment_to_str(b["alignment"], what) if "alignment" in b else "",
            ))
        audio = a.get("audioAsset")
        if audio is not None and not (isinstance(audio, Ref) and audio.name == "null"):
            c = bind(audio, ["uri", "name", "license", "author", "caption"])
            audio_file = as_str(c["uri"], what).removeprefix("asset:///")
            if audio_file != s.audio_file:
                raise DataError(f"{what}: Audio-Datei muss {s.audio_file} heißen, ist {audio_file}")
            s.audio = Audio(
                name=as_str(c["name"], what),
                license=as_str(c["license"], what),
                author=as_str(c["author"], what),
                caption=as_str(c["caption"], what)
            )
        species.append(s)
    return species


# ---------------------------------------------------------------------------
# Kotlin schreiben
# ---------------------------------------------------------------------------

def kstr(value):
    return '"' + value.replace("\\", "\\\\").replace('"', '\\"').replace("$", "\\$") + '"'


def kuri(value):
    return "null" if value is None else f"{kstr(value)}.toUri()"


def kalignment(value):
    if value in ALIGNMENTS:
        return f"Alignment.{value}"
    x, y = (float(v) for v in value.split(","))
    return f"BiasAlignment({x!r}f, {y!r}f)"


def klist(items, indent):
    if not items:
        return "listOf()"
    pad = " " * indent
    return "listOf(\n" + ",\n".join(pad + "    " + i for i in items) + "\n" + pad + ")"


def render_kotlin(species):
    used = set()
    out = []
    for s in species:
        desc = []
        for d in s.description:
            fn = "md" if "**" in d else "text"
            used.add(fn)
            desc.append(f"{fn}({kstr(d)})")
        images = []
        for img in s.images:
            fields = [
                f"resourceId = R.drawable.{img.file}",
                f"author = {kstr(img.author)}",
                f"url = {kuri(img.url)}",
                f"license = {kstr(img.license)}",
                f"authorUrl = {kuri(img.author_url)}",
            ]
            if img.caption:
                fields.append(f"caption = {kstr(img.caption)}")
            if img.alignment:
                used.add("BiasAlignment" if "," in img.alignment else "Alignment")
                fields.append(f"alignment = {kalignment(img.alignment)}")
            images.append("SpeciesImage(\n" + ",\n".join(" " * 16 + f for f in fields) + "\n" + " " * 12 + ")")
        lines = [
            f"    SpeciesEntry(",
            f"        {s.id}, {kstr(s.name)}, Gender.{s.gender},",
            f"        {klist(desc, 8)},",
            f"        {klist([kstr(t) for t in s.tips], 8)},",
            f"        imageResourceIdSq = R.drawable.{s.image_sq},",
            f"        images = {klist(images, 8)},",
            f"        season = Season.{s.season}" + ("," if s.difficult or s.audio else ""),
        ]
        if s.difficult:
            lines.append("        isDifficult = true" + ("," if s.audio else ""))
        if s.audio:
            a = s.audio
            lines += [
                "        audioAsset = AudioAsset(",
                f"            {kuri('asset:///' + s.audio_file)},",
                f"            {kstr(a.name)},",
                f"            {kstr(a.license)},",
                f"            {kstr(a.author)},",
                f"            {kstr(a.caption)}"
                "        )",
            ]
        lines.append("    )")
        out.append("\n".join(lines))

    imports = ["androidx.core.net.toUri", "berlin.mfn.naturblick.leicht.R",
               "berlin.mfn.naturblick.leicht.Season"]
    if "Alignment" in used:
        imports.append("androidx.compose.ui.Alignment")
    if "BiasAlignment" in used:
        imports.append("androidx.compose.ui.BiasAlignment")
    for fn in ("md", "text"):
        if fn in used:
            imports.append(f"berlin.mfn.naturblick.leicht.ui.{fn}")

    return (
        "/*\n"
        " * Copyright © 2026 Museum für Naturkunde Berlin.\n"
        " * This code is licensed under MIT license (see LICENSE.txt for details)\n"
        " */\n\n"
        "// Diese Datei wird mit \"scripts/species-sync pull <datei.xlsx>\" erzeugt.\n"
        "// Änderungen von Hand sind möglich, gehen aber beim nächsten pull verloren,\n"
        "// wenn sie nicht vorher mit \"scripts/species-sync push <datei.xlsx>\" in die Tabelle übernommen werden.\n\n"
        "package berlin.mfn.naturblick.leicht.data\n\n"
        + "".join(f"import {i}\n" for i in sorted(imports))
        + "\nval speciesList = listOf(\n"
        + ",\n".join(out)
        + "\n).sortedBy { it.name }\n"
    )


# ---------------------------------------------------------------------------
# Excel schreiben (push)
# ---------------------------------------------------------------------------

SHEET_SPECIES = "Arten"
SHEET_TEXTS = "Texte"
SHEET_IMAGES = "Bilder"

COLS_SPECIES = ["ID", "Name", "Artikel", "Jahreszeit", "Schwer", "Audio Titel", "Audio Autor", "Audio Lizenz", "Audio Artname"]
COLS_TEXTS = ["ID", "Art", "Typ", "Text"]
COLS_IMAGES = ["ID", "Art", "Datei", "Bildunterschrift", "Autor", "Autor-URL", "Quelle", "Lizenz", "Ausrichtung"]

WIDTHS = {"ID": 6, "Name": 18, "Art": 18, "Artikel": 9, "Jahreszeit": 12, "Schwer": 9, "Typ": 14,
          "Text": 90, "Datei": 22, "Bildunterschrift": 32, "Autor": 26,
          "Ausrichtung": 13, "Lizenz": 16, "Audio Lizenz": 16, "Audio Artname": 16}

HELP = [
    ("So funktioniert die Tabelle", None),
    ("Arten", "Eine Zeile pro Art. Die ID verbindet die Art mit den Zeilen in „Texte“ und „Bilder“."),
    ("", "Das quadratische Bild und die Tonaufnahme werden über den Namen gefunden: aus „Eichhörnchen“ wird"),
    ("", "eichhoernchen_sq (Bild) und eichhoernchen.mp3 (Ton). Wer eine Art umbenennt, muss auch diese Dateien umbenennen."),
    ("", "Audio Titel, Autor und Lizenz nur ausfüllen, wenn es eine Tonaufnahme gibt."),
    ("Texte", "Eine Zeile pro Satz. Die Reihenfolge der Zeilen ist die Reihenfolge in der App."),
    ("", "Typ „Beschreibung“ = Text über die Art, Typ „Tipp“ = Such-Tipp."),
    ("", "Fett schreiben: Wörter in zwei Sternchen setzen, z. B. Regenwürmer haben **keine** Beine."),
    ("Bilder", "Eine Zeile pro Bild, in der Reihenfolge der App. „Datei“ ist der Name ohne Endung (z. B. ameise_1)."),
    ("", "Ausrichtung (optional): leer = Mitte, z. B. TopCenter, oder zwei Zahlen von -1 bis 1, z. B. „0, -0.4“."),
    ("Neue Zeilen", "Bei neuen Zeilen in „Texte“ und „Bilder“ reicht die ID oder der Name der Art in „Art“."),
]


def add_table(ws, name, columns, rows, wrap=()):
    ws.append(columns)
    for row in rows:
        ws.append([("" if v is None else v) for v in row])
    last_row = max(ws.max_row, 2)
    ref = f"A1:{ws.cell(row=1, column=len(columns)).column_letter}{last_row}"
    table = Table(displayName=name, ref=ref)
    table.tableStyleInfo = TableStyleInfo(name="TableStyleMedium2", showRowStripes=True)
    ws.add_table(table)
    ws.freeze_panes = "A2"
    for idx, col in enumerate(columns, start=1):
        letter = ws.cell(row=1, column=idx).column_letter
        ws.column_dimensions[letter].width = WIDTHS.get(col, 30)
        if col in wrap:
            for cell in ws[letter][1:]:
                cell.alignment = XlAlignment(wrap_text=True, vertical="top")


def add_choice(ws, columns, column, choices, strict=True):
    letter = ws.cell(row=1, column=columns.index(column) + 1).column_letter
    dv = DataValidation(type="list", formula1='"' + ",".join(choices) + '"', allow_blank=True,
                        errorStyle="stop" if strict else "warning",
                        error=f"Bitte einen Wert aus der Liste wählen: {', '.join(choices)}")
    ws.add_data_validation(dv)
    dv.add(f"{letter}2:{letter}2000")


def write_excel(species, path):
    wb = Workbook()
    help_ws = wb.active
    help_ws.title = "Hinweise"
    for title, text in HELP:
        help_ws.append([title, text])
        if text is None:
            help_ws.cell(row=help_ws.max_row, column=1).font = Font(bold=True, size=14)
        else:
            help_ws.cell(row=help_ws.max_row, column=1).font = Font(bold=True)
    help_ws.column_dimensions["A"].width = 16
    help_ws.column_dimensions["B"].width = 110

    ws = wb.create_sheet(SHEET_SPECIES)
    add_table(ws, "Arten", COLS_SPECIES, [
        [s.id, s.name, GENDERS[s.gender], SEASONS[s.season], YES if s.difficult else NO,
         *((s.audio.name, s.audio.author, s.audio.license, s.audio.caption) if s.audio else [None] * 3)]
        for s in species
    ])
    add_choice(ws, COLS_SPECIES, "Artikel", list(GENDERS.values()))
    add_choice(ws, COLS_SPECIES, "Jahreszeit", list(SEASONS.values()))
    add_choice(ws, COLS_SPECIES, "Schwer", [YES, NO])

    ws = wb.create_sheet(SHEET_TEXTS)
    add_table(ws, "Texte", COLS_TEXTS, [
        row for s in species for row in
        [[s.id, s.name, TYPE_DESCRIPTION, d] for d in s.description] + [[s.id, s.name, TYPE_TIP, t] for t in s.tips]
    ], wrap=("Text",))
    add_choice(ws, COLS_TEXTS, "Typ", [TYPE_DESCRIPTION, TYPE_TIP])

    ws = wb.create_sheet(SHEET_IMAGES)
    add_table(ws, "Bilder", COLS_IMAGES, [
        [s.id, s.name, i.file, i.caption, i.author, i.author_url, i.url, i.license, i.alignment]
        for s in species for i in s.images
    ])
    licenses = sorted({i.license for s in species for i in s.images} |
                      {s.audio.license for s in species if s.audio})
    add_choice(ws, COLS_IMAGES, "Lizenz", licenses, strict=False)
    add_choice(wb[SHEET_SPECIES], COLS_SPECIES, "Audio Lizenz", licenses, strict=False)

    wb.active = 1
    wb.save(path)


# ---------------------------------------------------------------------------
# Excel einlesen (pull) mit Prüfungen
# ---------------------------------------------------------------------------

class Report:
    def __init__(self):
        self.errors, self.warnings = [], []

    def error(self, where, msg):
        self.errors.append(f"{where}: {msg}")

    def warn(self, where, msg):
        self.warnings.append(f"{where}: {msg}")


def read_rows(wb, sheet, columns, report):
    if sheet not in wb.sheetnames:
        raise DataError(f"Blatt „{sheet}“ fehlt in der Tabelle")
    ws = wb[sheet]
    header = [str(c.value).strip() if c.value is not None else "" for c in ws[1]]
    missing = [c for c in columns if c not in header]
    if missing:
        raise DataError(f"Blatt „{sheet}“: Spalten fehlen: {', '.join(missing)}")
    index = {c: header.index(c) for c in columns}
    rows = []
    for row_no, row in enumerate(ws.iter_rows(min_row=2, values_only=True), start=2):
        values = {}
        for col, idx in index.items():
            v = row[idx] if idx < len(row) else None
            if isinstance(v, float) and v.is_integer():
                v = int(v)
            if v is not None and not isinstance(v, str):
                v = str(v)
            if isinstance(v, str):
                stripped = " ".join(v.split()) if col not in ("Text",) else v.strip()
                if col == "Text" and "\n" in stripped:
                    report.error(f"{sheet} Zeile {row_no}", "Zeilenumbruch in der Zelle – bitte ein Satz pro Zeile")
                if col == "Text" and "  " in stripped:
                    report.warn(f"{sheet} Zeile {row_no}", "doppeltes Leerzeichen")
                    stripped = re.sub(" {2,}", " ", stripped)
                v = stripped or None
            values[col] = v
        if all(v is None for v in values.values()):
            continue
        rows.append((row_no, values))
    return rows


def drawable_exists(name):
    return any(RES_DIR.glob(f"drawable*/{name}.*"))


def check_url(value, where, column, report, required=True, allow_mail=False):
    if value is None:
        if required:
            report.error(where, f"„{column}“ fehlt")
        return
    pattern = r"(https?://|mailto:)\S+$" if allow_mail else r"https?://\S+$"
    if not re.match(pattern, value):
        report.error(where, f"„{column}“ ist keine gültige URL: {value}")


def parse_alignment(value, where, report):
    if value is None:
        return ""
    if value in ALIGNMENTS:
        return "" if value == "Center" else value
    # "x, y" mit Dezimalpunkt oder "x; y" (dann auch mit Dezimalkomma)
    parts = value.split(";") if ";" in value else value.split(",")
    if len(parts) == 2:
        try:
            x, y = (float(p.strip().replace(",", ".")) for p in parts)
            if -1 <= x <= 1 and -1 <= y <= 1:
                return f"{fmt_float(x)}, {fmt_float(y)}"
        except ValueError:
            pass
    report.error(where, f"Ausrichtung „{value}“ ungültig (leer, {', '.join(ALIGNMENTS)} oder „x, y“ mit Zahlen von -1 bis 1)")
    return ""


def check_text(text, where, report):
    if text.count("**") % 2:
        report.error(where, f"ungerade Anzahl ** (Fett nicht geschlossen): {text}")
    if not re.search(r"[.!?:]\**$", text):
        report.warn(where, f"endet nicht mit Satzzeichen: {text}")


def read_excel(path):
    report = Report()
    wb = load_workbook(path, data_only=True)
    gender_by_article = {v: k for k, v in GENDERS.items()}
    season_by_name = {v: k for k, v in SEASONS.items()}

    species, by_id, by_name = [], {}, {}
    for row_no, r in read_rows(wb, SHEET_SPECIES, COLS_SPECIES, report):
        where = f"{SHEET_SPECIES} Zeile {row_no}"
        if r["ID"] is None or not r["ID"].isdigit():
            report.error(where, f"ID fehlt oder ist keine Zahl: {r['ID']}")
            continue
        sid = int(r["ID"])
        if sid in by_id:
            report.error(where, f"ID {sid} doppelt")
            continue
        if r["Name"] is None:
            report.error(where, "Name fehlt")
            continue
        if r["Name"] in by_name:
            report.error(where, f"Name „{r['Name']}“ doppelt")
        if r["Artikel"] not in gender_by_article:
            report.error(where, f"Artikel muss der/die/das sein, ist „{r['Artikel']}“")
        if r["Jahreszeit"] not in season_by_name:
            report.error(where, f"Jahreszeit ungültig: „{r['Jahreszeit']}“")
        if r["Schwer"] not in (None, YES, NO):
            report.error(where, f"Schwer muss ja/nein sein, ist „{r['Schwer']}“")
        s = Species(
            id=sid, name=r["Name"],
            gender=gender_by_article.get(r["Artikel"], "FEMININE"),
            season=season_by_name.get(r["Jahreszeit"], "SPRING"),
            difficult=r["Schwer"] == YES,
        )
        same_slug = next((o for o in species if slug(o.name) == slug(s.name)), None)
        if same_slug is not None and same_slug.name != s.name:
            report.error(where, f"„{s.name}“ und „{same_slug.name}“ ergeben denselben Dateinamen „{slug(s.name)}“")
        if not drawable_exists(s.image_sq):
            report.error(where, f"quadratisches Bild „{s.image_sq}“ fehlt in res/drawable* (Name kommt aus dem Artnamen)")
        audio_cols = ["Audio Titel", "Audio Autor", "Audio Lizenz", "Audio Artname"]
        if any(r[c] for c in audio_cols):
            for c in audio_cols:
                if r[c] is None:
                    report.error(where, f"„{c}“ fehlt (Audio ist nur teilweise ausgefüllt)")
            if not (ASSETS_DIR / s.audio_file).exists():
                report.error(where, f"Audio-Datei „{s.audio_file}“ fehlt in app/src/main/assets (Name kommt aus dem Artnamen)")
            s.audio = Audio(r["Audio Titel"] or "", r["Audio Lizenz"] or "", r["Audio Autor"] or "", r["Audio Artname"] or "")
        elif (ASSETS_DIR / s.audio_file).exists():
            report.warn(where, f"{s.audio_file} liegt in assets, aber Audio Titel/Autor/Lizenz sind leer – kein Ton in der App")
        species.append(s)
        by_id[sid] = s
        by_name[s.name] = s

    def resolve(r, where):
        if r["ID"] is not None:
            s = by_id.get(int(r["ID"])) if r["ID"].isdigit() else None
            if s is None:
                report.error(where, f"keine Art mit ID {r['ID']}")
            elif r["Art"] and r["Art"] != s.name:
                report.warn(where, f"Spalte Art „{r['Art']}“ passt nicht zu ID {s.id} ({s.name}) – ID wird verwendet")
            return s
        if r["Art"] is not None:
            s = by_name.get(r["Art"])
            if s is None:
                report.error(where, f"keine Art mit Name „{r['Art']}“")
            return s
        report.error(where, "ID und Art fehlen")
        return None

    for row_no, r in read_rows(wb, SHEET_TEXTS, COLS_TEXTS, report):
        where = f"{SHEET_TEXTS} Zeile {row_no}"
        s = resolve(r, where)
        if r["Text"] is None:
            report.error(where, "Text fehlt")
            continue
        check_text(r["Text"], where, report)
        if s is None:
            continue
        if r["Typ"] == TYPE_DESCRIPTION:
            s.description.append(r["Text"])
        elif r["Typ"] == TYPE_TIP:
            if "**" in r["Text"]:
                report.error(where, "Fettdruck (**) ist in Tipps nicht möglich")
            s.tips.append(r["Text"])
        else:
            report.error(where, f"Typ muss „{TYPE_DESCRIPTION}“ oder „{TYPE_TIP}“ sein, ist „{r['Typ']}“")

    for row_no, r in read_rows(wb, SHEET_IMAGES, COLS_IMAGES, report):
        where = f"{SHEET_IMAGES} Zeile {row_no}"
        s = resolve(r, where)
        if r["Datei"] is None or not drawable_exists(r["Datei"]):
            report.error(where, f"Bilddatei „{r['Datei']}“ nicht in res/drawable* gefunden")
        for c in ("Autor", "Lizenz"):
            if r[c] is None:
                report.error(where, f"„{c}“ fehlt")
        check_url(r["Quelle"], where, "Quelle", report)
        check_url(r["Autor-URL"], where, "Autor-URL", report, required=False, allow_mail=True)
        alignment = parse_alignment(r["Ausrichtung"], where, report)
        if s is not None:
            s.images.append(Image(r["Datei"] or "", r["Autor"] or "", r["Quelle"] or "", r["Lizenz"] or "",
                                  r["Autor-URL"], r["Bildunterschrift"], alignment))

    for s in species:
        where = f"Art „{s.name}“"
        if not s.description:
            report.error(where, "keine Beschreibung")
        if not s.images:
            report.error(where, "keine Bilder")
        if not s.tips:
            report.warn(where, "keine Tipps")
    return species, report


# ---------------------------------------------------------------------------
# Kommandos
# ---------------------------------------------------------------------------

def cmd_push(args):
    species = read_kotlin()
    write_excel(species, args.xlsx)
    texts = sum(len(s.description) + len(s.tips) for s in species)
    images = sum(len(s.images) for s in species)
    print(f"{args.xlsx} geschrieben: {len(species)} Arten, {texts} Sätze, {images} Bilder")


def cmd_pull(args):
    species, report = read_excel(args.xlsx)
    for w in report.warnings:
        print(f"Warnung: {w}")
    for e in report.errors:
        print(f"Fehler:  {e}", file=sys.stderr)
    if report.errors:
        print(f"\n{len(report.errors)} Fehler – SpeciesList.kt wurde NICHT geändert.", file=sys.stderr)
        return 1
    if args.dry_run:
        print(f"Tabelle ist in Ordnung ({len(species)} Arten). --dry-run: nichts geschrieben.")
        return 0
    SPECIES_LIST.write_text(render_kotlin(species), encoding="utf-8")
    print(f"{SPECIES_LIST.relative_to(ROOT)} geschrieben: {len(species)} Arten"
          + (f", {len(report.warnings)} Warnungen" if report.warnings else ""))
    return 0


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = parser.add_subparsers(dest="command", required=True)
    p = sub.add_parser("push", help="SpeciesList.kt -> Excel")
    p.add_argument("xlsx", type=Path)
    p.set_defaults(func=cmd_push)
    p = sub.add_parser("pull", help="Excel -> SpeciesList.kt")
    p.add_argument("xlsx", type=Path)
    p.add_argument("--dry-run", action="store_true", help="nur prüfen, nichts schreiben")
    p.set_defaults(func=cmd_pull)
    args = parser.parse_args()
    try:
        return args.func(args) or 0
    except DataError as e:
        print(f"Fehler: {e}", file=sys.stderr)
        return 1


if __name__ == "__main__":
    sys.exit(main())
