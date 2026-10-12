/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import android.net.Uri
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.util.appendLineWithBold

data class AudioAsset(
    val uri: Uri,
    val name: String,
    val license: String,
    val author: String,
    val url: Uri,
    val authorUrl: Uri?
) {
    val copyright: Copyright
        get() =
            Copyright(license, author, url.toString(), authorUrl?.toString())
}

enum class Gender(
    val nominative: String,
    val accusative: String,
    val indefiniteNominative: String,
    val indefiniteAccusative: String
) {
    MASCULINE("der", "den", "ein", "einen"),
    FEMININE("die", "die", "eine", "eine"),
    NEUTRUM("das", "dem", "ein", "ein")
}

data class Copyright(
    val license: String,
    val author: String,
    val url: String,
    val authorUrl: String?
)

data class SpeciesEntry(
    val id: Int,
    val name: String,
    val gender: Gender,
    val description: AnnotatedString,
    val tip: String,
    val imageResourceIdSq: Int,
    val imageResourceIdPan: Int,
    val imageLicense: String,
    val imageAuthor: String,
    val imageUrl: Uri,
    val imageAuthorUrl: Uri?,
    val audioAsset: AudioAsset? = null,
    val season: List<Season>,
    val isDifficult: Boolean = false
) {
    val imageCopyright: Copyright
        get() = Copyright(
            imageLicense,
            imageAuthor,
            imageUrl.toString(),
            imageAuthorUrl?.toString()
        )

    val article = gender.nominative
    val articleAccusative = gender.accusative

    val indefiniteArticle = gender.indefiniteNominative
    val indefiniteArticleAccusative = gender.indefiniteAccusative
}


val speciesList = listOf(
    SpeciesEntry(
        1, "Hummel", Gender.FEMININE, buildAnnotatedString {
            appendLine("Hummeln sind rund und dicht behaart.")
            appendLine("Sie haben 2 durchsichtige Flügel.")
            appendLine("Sie besuchen viele Blüten.")
            appendLine("Sie fliegen auch an kühlen Tagen.")
            appendLine("Es gibt viele verschiedene Hummeln.")
            appendLine("Hummeln sind Insekten.")
            append("Insekten haben 6 Beine.")
        }, buildString {
            appendLine("Suche auf Blumen im Garten oder am Weg-Rand.")
            append("Warte ruhig an einer Blüte.")
        },
        imageResourceIdSq = R.drawable.hummel_sq,
        imageResourceIdPan = R.drawable.hummel_pan,
        imageAuthor = "",
        imageUrl = "".toUri(),
        imageLicense = "",
        imageAuthorUrl = null,
        audioAsset = AudioAsset(
            "asset:///0594_Hummel_Fluggeraeusche.mp3".toUri(),
            "Flug-Geräusche",
            "CC BY-SA 3.0",
            "Günter Tembrock",
            "https://suche.tierstimmenarchiv.de/search/showdetails.html?unique_identifier=TSA:0594_Hummel_Fluggeraeusche".toUri(),
            null
        ),
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        2, "Libelle", Gender.FEMININE, buildAnnotatedString {
            appendLine("Libellen haben 4 durchsichtige Flügel.")
            appendLine("Sie haben einen langen Körper.")
            appendLine("Sie haben große Augen.")
            appendLine("Sie fliegen sehr schnell.")
            appendLine("Die Jungen leben im Wasser.")
            appendLine("Es gibt viele verschiedene Libellen.")
            appendLine("Libellen sind Insekten.")
            append("Insekten haben 6 Beine.")
        }, buildString {
            appendLine("Suche am Teich oder am Bach.")
            appendLine("Warte am Ufer.")
            append("Libellen fliegen hin und her.")
        },
        imageResourceIdSq = R.drawable.libelle_sq,
        imageResourceIdPan = R.drawable.libelle_pan,
        imageAuthor = "Loz (L. B. Tettenborn)",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Coenagrion_puella_3(loz).jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        3, "Schmetterling", Gender.MASCULINE, buildAnnotatedString {
            appendLine("Schmetterlinge haben 4 Flügel.")
            appendLine("Sie trinken Nektar aus Blüten.")
            appendLine("Sie leben zuerst als Raupen.")
            appendLine("Später wird aus der Raupe der Schmetterling.")
            appendLine("Es gibt viele verschiedene Schmetterlinge.")
            appendLine("Sie können viele verschiedene Farben und Muster haben.")
            appendLine("Schmetterlinge sind Insekten.")
            append("Insekten haben 6 Beine.")
        }, buildString {
            appendLine("Suche Schmetterlinge auf einer Wiese oder im Garten.")
            append("Sie fliegen bei Sonne.")
        },
        imageResourceIdSq = R.drawable.kl_kohlweissling_sq,
        imageResourceIdPan = R.drawable.kl_kohlweissling_pan,
        imageAuthor = "Darkone",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Kleiner_Kohlweissling_Pieris_rapae_Profil.jpg?uselang=de".toUri(),
        imageLicense = "CC BY-SA 2.5",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        4, "Brennnessel", Gender.FEMININE, buildAnnotatedString {
            appendLine("Brennnesseln sind grüne Pflanzen.")
            appendLine("Sie haben gezackte Blätter.")
            appendLine("Sie können auf der Haut brennen.")
            appendLineWithBold("Es ist", "nicht", "gefährlich.")
            appendLineWithBold("Fasse sie trotzdem besser", "nicht", "an.")
            appendLine("Viele Raupen von Schmetterlingen fressen Brennnesseln.")
            append("Menschen nutzen die Blätter für Tee.")
        }, buildString {
            append("Suche Brennnesseln am Weg-Rand oder am Zaun.")
        },
        imageResourceIdSq = R.drawable.brennnessel_sq,
        imageResourceIdPan = R.drawable.brennnessel_pan,
        imageAuthor = "Krzysztof Ziarnek Kenraiz",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Urtica_urens_kz1.jpg".toUri(),
        imageLicense = "CC BY-SA 4.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        5, "Klee", Gender.MASCULINE, buildAnnotatedString {
            appendLine("Klee ist eine Pflanze.")
            appendLine("Er hat meist 3 Blätter.")
            appendLine("Die Blüten sind weiß oder rosa.")
            appendLine("Es gibt meistens sehr viel Klee an einem Ort.")
            appendLine("Er gibt Nahrung für viele Hummeln.")
            appendLine("Viele Tiere fressen Klee.")
            append("Klee mit 4 Blättern soll Glück bringen.")
        }, buildString {
            append("Suche Klee auf einer Wiese, im Rasen oder am Weg-Rand. ")
        },
        imageResourceIdSq = R.drawable.klee_sq,
        imageResourceIdPan = R.drawable.klee_pan,
        imageAuthor = "Algirdas",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Trifolium_repens1.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        6, "Distel", Gender.FEMININE, buildAnnotatedString {
            appendLine("Disteln sind Pflanzen.")
            appendLine("Sie haben einen runden Blüten-Kopf.")
            appendLine("Er ist lila oder rosa.")
            appendLine("Die Blätter haben spitze Stacheln.")
            appendLine("Sie geben Nahrung für viele Hummeln und Schmetterlinge.")
            append("Vögel fressen die Samen.")
        }, buildString {
            append("Suche Disteln auf einer sonnigen Wiese.")
        },
        imageResourceIdSq = R.drawable.kratzdistel_sq,
        imageResourceIdPan = R.drawable.kratzdistel_pan,
        imageAuthor = "Ivar Leidus",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Cirsium_arvense_-_p%C3%B5ldohakas.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        7, "Ahorn", Gender.MASCULINE, buildAnnotatedString {
            appendLine("Der Ahorn ist ein Baum.")
            appendLine("Seine Blätter haben 5 Spitzen.")
            appendLine("Sie sehen fast wie eine Hand aus.")
            appendLine("Die Früchte haben zwei Flügel.")
            appendLine("Sie drehen sich beim Fallen durch die Luft.")
            appendLine("Im Herbst sind die Blätter gelb oder rot.")
            appendLine("Er gibt im Frühling vielen Insekten Nahrung.")
            append("Es gibt verschiedene Ahorn Bäume.")
        }, buildString {
            append("Suche Ahorn im Park oder am Straßenrand.")
        },
        imageResourceIdSq = R.drawable.ahorn_sq,
        imageResourceIdPan = R.drawable.ahorn_pan,
        imageAuthor = "",
        imageUrl = "".toUri(),
        imageLicense = "",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        8, "Meise", Gender.FEMININE, buildAnnotatedString {
            appendLine("Meisen sind kleine Vögel.")
            appendLine("Sie hüpfen schnell durch Bäume und Sträucher.")
            appendLine("Sie können mit dem Kopf nach unten an Ästen hängen.")
            appendLine("Sie haben einen kurzen Schnabel.")
            append("Im Frühling füttern sie ihre Jungen mit Raupen.")
        }, buildString {
            appendLine("Schau in Bäume und Sträucher.")
            append("Höre auf ihren Gesang.")
        },
        imageResourceIdSq = R.drawable.blaumeise_sq,
        imageResourceIdPan = R.drawable.blaumeise_pan,
        imageAuthor = "Francis Franklin",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Eurasian_blue_tit_Lancashire.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = AudioAsset(
            "asset:///bird_e6dc8d1f_631fc92e15.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://naturblick.museumfuernaturkunde.berlin/species/portrait/29132".toUri(),
            null
        ),
        season = listOf(Season.SUMMER)
    ),
    SpeciesEntry(
        9, "Eiche", Gender.FEMININE, buildAnnotatedString {
            appendLine("Die Eiche ist ein großer Baum.")
            appendLine("Ihre Blätter haben runde Ausbuchtungen.")
            appendLine("Die Früchte heißen Eicheln.")
            appendLine("Die Eicheln reifen im September und Oktober.")
            appendLine("Viele Tiere suchen Eicheln als Nahrung. ")
            appendLine("Alte Eichen bieten vielen Tieren einen Lebens-Raum.")
            appendLine("Manche Eichen werden über 500 Jahre alt.")
            append("Es gibt verschiedene Eichen.")
        }, buildString {
            append("Suche in Parks und an Waldrändern.")
        },
        imageResourceIdSq = R.drawable.eiche_sq,
        imageResourceIdPan = R.drawable.eiche_pan,
        imageAuthor = "Nikanos",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Quercus_Robur_031.jpg".toUri(),
        imageLicense = "CC BY-SA 2.5",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN)
    ),
    SpeciesEntry(
        10, "Wanze", Gender.FEMININE, buildAnnotatedString {
            appendLine("Die Wanze ist ein kleines Tier mit sechs Beinen.")
            appendLine("Es gibt verschiedene Wanzen.")
            appendLine("Viele haben einen breiten, flachen Körper.")
            appendLine("Es gibt Wanzen in vielen Farben.")
            appendLine("Manche sind grün, andere braun oder rot-schwarz.")
            appendLine("Wanzen sind Insekten.")
            appendLine("Viele Wanzen saugen Pflanzensaft.")
            appendLine("Manche Wanzen können einen starken Geruch abgeben.")
            append("So schützen sie sich vor Feinden.")
        }, buildString {
            appendLine("Viele Wanzen suchen im Herbst einen Platz für den Winter.")
            appendLine("Sie verstecken sich zum Beispiel unter Laub, in Ritzen oder unter Baumrinde.")
            appendLine("Schau vorsichtig unter Blätter.  ")
            appendLine("Lass Verstecke danach wieder so liegen, wie du sie gefunden hast. ")
            append("Die roten Feuerwanzen findet man manchmal in großen Gruppen.")
        },
        imageResourceIdSq = R.drawable.wanze_sq,
        imageResourceIdPan = R.drawable.wanze_pan,
        imageAuthor = "",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Pyrrhocoris_apterus_(aka).jpg".toUri(),
        imageLicense = "CC BY-SA 2.5",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN)
    ),
    SpeciesEntry(
        11, "Nacktschnecke", Gender.FEMININE, buildAnnotatedString {
            appendLine("Es gibt verschiedene Nacktschnecken.")
            appendLine("Nacktschnecken haben kein sichtbares Schneckenhaus.")
            appendLine("Ihr Körper ist weich und länglich.")
            appendLine("Sie bewegen sich langsam auf einer Schleimspur fort.")
            appendLine("Auf ihrem Kopf sitzen Fühler.")
            appendLine("Mit den oberen Fühlern können sie sehen und fühlen.")
            appendLine("Ihr Schleim hilft ihnen, über den Boden zu gleiten.")
            append("Nach Regen sind Nacktschnecken oft besonders aktiv.")
        }, buildString {
            appendLine("Suche am besten morgens oder nach Regen.")
            appendLine("Auf dem Boden oder auf Blättern können glänzende Schleimspuren zu sehen sein.")
            appendLine("Schau auf feuchtem Laub, unter Büschen und an morschem Holz.")
            append("Bei Trockenheit verstecken sie sich.")
        },
        imageResourceIdSq = R.drawable.schnecke_sq,
        imageResourceIdPan = R.drawable.schnecke_pan,
        imageAuthor = "Aiwok",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Arion_vulgaris_1.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN)
    ),
    SpeciesEntry(
        12, "Gans", Gender.FEMININE, buildAnnotatedString {
            appendLine("Die Gans ist ein großer Vogel mit einem langen Hals und kräftigem Körper.")
            appendLine("Sie hat Schwimmhäute zwischen den Zehen.")
            appendLine("Damit kann sie gut schwimmen.")
            appendLine("Es gibt verschiedene Gänse.")
            appendLine("Viele Wildgänse leben an Seen, Flüssen und auf Wiesen.")
            appendLine("Viele Gänse ziehen im Herbst in wärmere Gegenden.")
            appendLine("Manche Gänse kommen aus dem Norden zu uns.")
            appendLine("Sie ruhen sich hier aus und fressen.")
            appendLine("Andere Gänse bleiben das ganze Jahr über in der Gegend.")
            append("Auf ihrem Flug rufen sie laut.")
        }, buildString {
            appendLine("Schau an Seen, Teichen und auf großen Wiesen.")
            appendLine("Im Herbst sieht man manchmal große Gruppen auf Wiesen und Feldern.")
            appendLine("Höre in den Himmel: Oft hörst du die Gänse, bevor du sie siehst.")
            appendLine("Oft fliegen sie in einer V-Form.")
            append("So kann man sie am Himmel gut erkennen.")
        },
        imageResourceIdSq = R.drawable.gans_sq,
        imageResourceIdPan = R.drawable.gans_pan,
        imageAuthor = "Acabashi",
        imageUrl = "https://commons.wikimedia.org/wiki/File:%27Anser_anser%27_Greylag_goose_in_Lordship_Recreation_Ground_Haringey_London_England_1.jpg".toUri(),
        imageLicense = "CC BY-SA 4.0",
        imageAuthorUrl = null,
        season = listOf(Season.AUTUMN),
        audioAsset = AudioAsset(
            "asset:///graugans.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        13, "Weide", Gender.FEMININE, buildAnnotatedString {
            appendLine("Weiden sind Bäume oder Sträucher.")
            appendLine("Es gibt verschiedene Weiden.")
            appendLine("Viele Weiden wachsen an Flüssen, Bächen und Seen.")
            appendLine("Ihre Zweige sind oft lang und biegsam.")
            appendLine("Die Blätter sind bei vielen Arten schmal und länglich.")
            appendLine("Im Herbst werden die Blätter gelb und fallen ab.")
            appendLine("Einige Schmetterlings-Raupen fressen Weidenblätter.")
            append("Andere Tiere nutzen die Zweige als Versteck.")
        }, buildString {
            append("Suche an Ufern, in Parks und auf feuchten Wiesen.")
        },
        imageResourceIdSq = R.drawable.weide_sq,
        imageResourceIdPan = R.drawable.weide_pan,
        imageAuthor = "Liné1",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Salix_alba_%27Tristis%27_02_by_Line1.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN)
    ),
    // SCHWER
    SpeciesEntry(
        14, "Walnuss", Gender.FEMININE, buildAnnotatedString {
            appendLine("Der Walnussbaum ist groß.")
            appendLine("Seine Blätter bestehen aus mehreren kleinen Blättern.")
            appendLine("Wenn du ein Blatt vorsichtig zwischen den Fingern reibst, riecht es kräftig.")
            appendLine("Die Walnüsse reifen meistens im September und Oktober.")
            appendLine("Ihre äußere Hülle ist zuerst grün.")
            appendLine("Später wird sie braun und platzt auf.")
            appendLine("Dann fällt die Walnuss heraus.")
            append("Ein Walnussbaum kann bis zu 200 Jahre alt werden.")
        }, buildString {
            appendLine("Suche in Gärten und Parks.")
            appendLine("Schau nach großen Bäumen und ihren Früchten.")
            append("Walnussbäume stehen nicht überall.")
        },
        imageResourceIdSq = R.drawable.walnuss_sq,
        imageResourceIdPan = R.drawable.walnuss_pan,
        imageAuthor = "Rasbak",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Juglans_regia_Broadview.jpg".toUri(),
        imageLicense = "GFDL 1.2",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN),
        isDifficult = true
    ),
    SpeciesEntry(
        15, "Rosskastanie", Gender.FEMININE, buildAnnotatedString {
            appendLine("Die Rosskastanie ist ein großer Baum.")
            appendLine("Ihre Blätter sind groß.")
            appendLine("Ein Blatt besteht aus mehreren kleineren Teilen.")
            appendLine("Im Herbst fallen braune Kastanien auf den Boden.")
            appendLine("Sie stecken zuerst in einer grünen Hülle mit Stacheln.")
            appendLine("Die Früchte reifen meistens im September und Oktober.")
            append("Man kann die Kastanien nicht essen.")
        }, buildString {
            appendLine("Suche in Parks und auf Spiel-Plätzen.")
            append("Ohne Früchte kann es schwieriger sein, den Baum zu erkennen.")
        },
        imageResourceIdSq = R.drawable.kastanie_sq,
        imageResourceIdPan = R.drawable.kastanie_pan,
        imageAuthor = "Alice Kracht",
        imageUrl = "https://offene-naturfuehrer.de/web/Datei:Aesculus_hippocastanum_(14).JPG".toUri(),
        imageLicense = "CC BY-SA 4.0",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN),
        isDifficult = true
    ),
    SpeciesEntry(
        16, "Rotkehlchen", Gender.FEMININE, buildAnnotatedString {
            appendLine("Das Rotkehlchen ist ein kleiner Vogel.")
            appendLine("Seine Brust und seine Kehle sind orange-rot.")
            appendLine("Sein Rücken ist braun. Sein Bauch ist hell.")
            appendLine("Sie fressen kleine Tiere.")
            appendLine("Dazu gehören Insekten, Spinnen, Würmer und Schnecken.")
            appendLine("Einige Rotkehlchen ziehen im Herbst in wärmere Gebiete.")
            appendLine("Andere bleiben hier.")
            appendLine("Ihr Gesang ist fast das ganze Jahr zu hören.")
            appendLine("Manchmal singen sie sogar nachts.")
            append("Das passiert besonders oft in der Nähe von Straßen-Laternen.")
        }, buildString {
            appendLine("Suche in Gärten, Parks und auf Friedhöfen.")
            appendLine("Bleib ruhig stehen und lausche.")
            appendLine("Du kannst das Rotkehlchen oft hören, bevor du es siehst.")
            appendLine("Besonders nach Regen kann das Rotkehlchen gut zu hören sein.")
            appendLine("Es hüpft auf dem Boden und sucht zwischen den Blättern nach Nahrung.")
            append("Manchmal siehst du es in einer Hecke sitzen.")
        },
        imageResourceIdSq = R.drawable.rotkehlchen_sq,
        imageResourceIdPan = R.drawable.rotkehlchen_pan,
        imageAuthor = "Diego Delso",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Petirrojo_europeo_(Erithacus_rubecula),_Tierpark_Hellabrunn,_M%C3%BAnich,_Alemania,_2012-06-17,_DD_01.JPG".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = AudioAsset(
            "asset:///rotkehlchen.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = listOf(Season.AUTUMN),
        isDifficult = true
    ),
    SpeciesEntry(
        17, "Eichhörnchen", Gender.NEUTRUM, buildAnnotatedString {
            appendLine("Das Eichhörnchen hat einen langen, buschigen Schwanz.")
            appendLine("Sein Fell kann rot, braun oder fast schwarz sein.")
            appendLine("Sein Bauch ist weiß oder cremefarben.")
            appendLine("Im Herbst sammelt es Nüsse und Samen.")
            appendLine("Es versteckt einen Teil seiner Nahrung im Boden.")
            appendLine("So hat es im Winter etwas zu fressen.")
            appendLine("Manche versteckten Samen wachsen später zu neuen Pflanzen.")
            appendLine("Ihre Zähne wachsen das ganze Leben lang.")
            append("Deshalb müssen sie regelmäßig harte Nahrung nagen.")
        }, buildString {
            appendLine("Suche in Parks mit vielen Bäumen.")
            appendLine("Schau auf die Baum-Stämme und in die Äste.")
            appendLine("Bleib eine Weile ruhig stehen.")
            appendLine("Du kannst auch angeknabberte Nüsse finde")
            appendLine("Du kannst kleine Pfoten-Abdrücke im feuchten Boden sehen.")
            appendLine("Hoch oben in Bäumen gibt es manchmal ein rundes Nest.")
            append("Es heißt Kobel.")
        },
        imageResourceIdSq = R.drawable.eichhoernchen_sq,
        imageResourceIdPan = R.drawable.eichhoernchen_pan,
        imageAuthor = "Petra Taenzer",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Eichh%C3%B6rnchen_(132716067).jpeg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = AudioAsset(
            "asset:///eichhoernchen.mp3".toUri(),
            "Keckern",
            "CC BY-SA 3.0",
            "Gnensch",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = listOf(Season.AUTUMN),
        isDifficult = true
    ),
    SpeciesEntry(
        18, "Rotfuchs", Gender.FEMININE, buildAnnotatedString {
            appendLine("Der Rotfuchs hat meistens rotbraunes Fell.")
            appendLine("Sein Bauch ist heller.")
            appendLine("Sein Schwanz ist lang und buschig.")
            appendLine("Die Spitze ist oft weiß.")
            appendLine("Füchse leben auch in Städten.")
            appendLine("Sie finden Nahrung und Verstecke in Gärten, Parks und auf Friedhöfen.")
            appendLine("Sie fressen zum Beispiel kleine Tiere und Regenwürmer.")
            appendLine("Ein Rotfuchs kann ungefähr 40 verschiedene Laute machen.")
            appendLine("Manche Laute klingen wie ein heiserer Schrei.")
            append("Andere klingen wie Hunde-Bellen.")
        }, buildString {
            appendLine("Suche früh am Morgen oder am Abend in ruhigen Parks.")
            appendLine("Füchse sind vorsichtig und oft schnell wieder weg.")
            appendLine("Ihre Spuren zu finden ist manchmal leichter.")
            appendLine("Im weichen Boden kannst du Pfoten-Abdrücke finden.")
            appendLine("Oft liegen sie fast wie an einer Schnur hintereinander.")
            append("Die Spuren können auch von einem Hund stammen.")
        },
        imageResourceIdSq = R.drawable.fuchs_sq,
        imageResourceIdPan = R.drawable.fuchs_pan,
        imageAuthor = "Martin Mecnarowski",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Vulpes_vulpes_1_%28Martin_Mecnarowski%29.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = AudioAsset(
            "asset:///fuchs.mp3".toUri(),
            "Fuchsruf",
            "CC BY-SA 3.0",
            "Gnensch",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = listOf(Season.AUTUMN),
        isDifficult = true
    ),
    SpeciesEntry(
        19, "Igel", Gender.MASCULINE, buildAnnotatedString {
            appendLine("Der Igel hat viele harte Stacheln.")
            appendLine("Die Stacheln sind auf seinem Rücken und auf seinem Kopf.")
            appendLine("Die Stacheln sind besondere Haare.")
            appendLine("Bei Gefahr rollt der Igel sich zu einer Kugel zusammen.")
            appendLine("Im Herbst sucht der Igel einen sicheren Platz für den Winter.")
            appendLine("Von Oktober bis März macht er meistens Winterschlaf.")
            appendLine("Igel schlafen in Laub-Haufen.")
            appendLine("Ein Laub-Haufen ist aber kein Beweis dafür, dass dort ein Igel lebt.")
            append("Lass Laub-Haufen liegen und störe sie nicht.")
        }, buildString {
            appendLine("Igel sind nachts unterwegs.")
            appendLine("Oft sieht man sie nicht.")
            appendLine("Suche deshalb auch nach ihren Spuren.")
            append("Du findest vielleicht kleine Pfoten-Abdrücke im feuchten Boden.")
        },
        imageResourceIdSq = R.drawable.igel_sq,
        imageResourceIdPan = R.drawable.igel_pan,
        imageAuthor = "Jörg Hempel",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Erinaceus_europaeus_LC0119.jpg".toUri(),
        imageLicense = "CC BY-SA 2.0",
        imageAuthorUrl = null,
        audioAsset = AudioAsset(
            "asset:///igel.mp3".toUri(),
            "Schnaufen und Boxen",
            "CC BY-SA 3.0",
            "Tembrock",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = listOf(Season.AUTUMN),
        isDifficult = true
    ),
    SpeciesEntry(
        20, "Amsel", Gender.FEMININE, buildAnnotatedString {
            appendLine("Das Männchen ist schwarz und hat einen gelben Schnabel.")
            appendLine("Das Weibchen ist braun.")
            appendLine("Amseln hüpfen oft über den Boden.")
            appendLine("Dort suchen sie nach Futter.")
            appendLine("Sie fressen Würmer, Insekten und Beeren.")
            appendLine("Junge Amseln sehen anders aus als ihre Eltern.")
            appendLine("Sie haben braune Federn mit hellen Flecken.")
            append("Amseln erkennen gute Futterplätze. Sie suchen oft an denselben Stellen nach Würmern.")
        }, buildString {
            appendLine("Suche im Garten oder Park.")
            appendLine("Amseln leben oft in der Nähe von Menschen. Man kann sie gut hören und sehen.")
        },
        imageResourceIdSq = R.drawable.amsel_sq,
        imageResourceIdPan = R.drawable.amsel_pan,
        imageAuthor = "Romate",
        imageUrl = "".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER),
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///amsel.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Günter Tembrock",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        21, "Teichfrosch", Gender.MASCULINE, buildAnnotatedString {
            appendLine("Er ist meistens grün und hat dunkle Flecken auf dem Rücken.")
            appendLine("Er hat lange Hinterbeine.")
            appendLine("Damit kann er weit springen.")
            appendLine("Seine Füße helfen ihm beim Schwimmen.")
            appendLine("Bei Gefahr springt er schnell ins Wasser.")
            appendLine("Teichfrösche fressen Insekten und andere kleine Tiere.")
            append("Die Männchen quaken und rufen im Sommer die Weibchen.")
        }, buildString {
            appendLine("Suche an Teichen und Seen.")
            appendLine("Oft hört man den Frosch zuerst.")
            append("Zwischen den Pflanzen ist er gut versteckt.")
        },
        imageResourceIdSq = R.drawable.teichfrosch_sq,
        imageResourceIdPan = R.drawable.teichfrosch_pan,
        imageAuthor = "Grand-Duc, Niabot",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Rana_esculenta_on_Nymphaea_edit.JPG".toUri(),
        imageLicense = "CC BY 3.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER),
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///teichfrosch.mp3".toUri(),
            "Quaken",
            "CC BY-SA 3.0",
            "T. Trilar (PMSL)",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        22, "Tagpfauenauge", Gender.NEUTRUM, buildAnnotatedString {
            appendLine("Das Tagpfauenauge ist ein auffälliger Schmetterling.")
            appendLine("Seine Flügel sind orange, braun und schwarz.")
            appendLine("Auf jedem Flügel hat es einen großen Fleck.")
            appendLine("Der Fleck sieht wie ein Auge aus.")
            appendLine("Bei Gefahr öffnet es schnell seine Flügel.")
            appendLine("Die großen Augen-Flecken können Feinde erschrecken.")
            appendLine("Seine Raupen fressen Brennnesselblätter.")
            append  ("Es überwintert an geschützten Orten.")
        }, buildString {
            appendLine("Es fliegt im Sommer durch Gärten, über Wiesen und an Wegrändern.")
            appendLine("Suche an sonnigen Stellen mit vielen Blüten.")
            append("Nicht immer hat man Glück einen zu sehen.")
        },
        imageResourceIdSq = R.drawable.tagpfauenauge_sq,
        imageResourceIdPan = R.drawable.tagpfauenauge_pan,
        imageAuthor = "Andreas Eichler",
        imageUrl = "https://commons.wikimedia.org/wiki/File:2014.04.12.-10-Kirschgartshaeuser_Schlaege_Mannheim-Tagpfauenauge.jpg".toUri(),
        imageLicense = "CC BY-SA 4.0",
        imageAuthorUrl = null,
        season = listOf(Season.SUMMER),
        isDifficult = true
    )
    ).sortedBy { it.name }