/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import android.net.Uri
import androidx.compose.ui.text.AnnotatedString
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.ui.bas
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
    val url: String?,
    val authorUrl: String?
)

data class SpeciesImage(
    val resourceId: Int,
    val license: String,
    val author: String,
    val url: Uri?,
    val authorUrl: Uri?
) {
    val copyright: Copyright
        get() = Copyright(
            license,
            author,
            url?.toString(),
            authorUrl?.toString()
        )
}

data class SpeciesEntry(
    val id: Int,
    val name: String,
    val gender: Gender,
    val description: List<AnnotatedString>,
    val tip: List<String>,
    val imageResourceIdSq: Int,
    val images: List<SpeciesImage>,
    val audioAsset: AudioAsset? = null,
    val season: Season,
    val isDifficult: Boolean = false
) {
    val article = gender.nominative
    val articleAccusative = gender.accusative

    val indefiniteArticle = gender.indefiniteNominative
    val indefiniteArticleAccusative = gender.indefiniteAccusative
}


val speciesList = listOf(
    SpeciesEntry(
        1, "Hummel", Gender.FEMININE,
        listOf(
            bas { append("Hummeln sind rund und dicht behaart.") },
            bas { append("Sie haben 2 durchsichtige Flügel.") },
            bas { append("Sie besuchen viele Blüten.") },
            bas { append("Sie fliegen auch an kühlen Tagen.") },
            bas { append("Es gibt viele verschiedene Hummeln.") },
            bas { append("Hummeln sind Insekten.") },
            bas { append("Insekten haben 6 Beine.") }
        ),
        listOf(
            "Suche auf Blumen im Garten oder am Weg-Rand.",
            "Warte ruhig an einer Blüte."
        ),
        imageResourceIdSq = R.drawable.hummel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.hummel_pan,
                author = "Mike Duchstein",
                url = "https://commons.wikimedia.org/wiki/File:Bombus_terrestris_Dunkle_Erdhummel_buff-tailed_bumblebee_MD285.jpg".toUri(),
                license = "CC BY-SA 4.0 - Wikimedia",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Mike_Duchstein".toUri()
            )
        ),
        audioAsset = AudioAsset(
            "asset:///0594_Hummel_Fluggeraeusche.mp3".toUri(),
            "Flug-Geräusche",
            "CC BY-SA 3.0",
            "Günter Tembrock",
            "https://suche.tierstimmenarchiv.de/search/showdetails.html?unique_identifier=TSA:0594_Hummel_Fluggeraeusche".toUri(),
            null
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        2, "Libelle", Gender.FEMININE,
        listOf(
            bas { append("Libellen haben 4 durchsichtige Flügel.") },
            bas { append("Sie haben einen langen Körper.") },
            bas { append("Sie haben große Augen.") },
            bas { append("Sie fliegen sehr schnell.") },
            bas { append("Die Jungen leben im Wasser.") },
            bas { append("Es gibt viele verschiedene Libellen.") },
            bas { append("Libellen sind Insekten.") },
            bas { append("Insekten haben 6 Beine.") }
        ),
        listOf(
            "Suche am Teich oder am Bach.",
            "Warte am Ufer.",
            "Libellen fliegen hin und her."
        ),
        imageResourceIdSq = R.drawable.libelle_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.libelle_pan,
                author = "Loz (L. B. Tettenborn)",
                url = "https://commons.wikimedia.org/wiki/File:Coenagrion_puella_3(loz).jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        3, "Schmetterling", Gender.MASCULINE,
        listOf(
            bas { append("Schmetterlinge haben 4 Flügel.") },
            bas { append("Sie trinken Nektar aus Blüten.") },
            bas { append("Sie leben zuerst als Raupen.") },
            bas { append("Später wird aus der Raupe der Schmetterling.") },
            bas { append("Es gibt viele verschiedene Schmetterlinge.") },
            bas { append("Sie können viele verschiedene Farben und Muster haben.") },
            bas { append("Schmetterlinge sind Insekten.") },
            bas { append("Insekten haben 6 Beine.") }
        ),
        listOf(
            "Suche Schmetterlinge auf einer Wiese oder im Garten.",
            "Sie fliegen bei Sonne."
        ),
        imageResourceIdSq = R.drawable.kl_kohlweissling_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.kl_kohlweissling_pan,
                author = "Darkone",
                url = "https://commons.wikimedia.org/wiki/File:Kleiner_Kohlweissling_Pieris_rapae_Profil.jpg?uselang=de".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Darkone".toUri()
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        4, "Brennnessel", Gender.FEMININE,
        listOf(
            bas { append("Brennnesseln sind grüne Pflanzen.") },
            bas { append("Sie haben gezackte Blätter.") },
            bas { append("Sie können auf der Haut brennen.") },
            bas {
                appendLineWithBold("Es ist", "nicht", "gefährlich.")
            },
            bas {
                appendLineWithBold("Fasse sie trotzdem besser", "nicht", "an.")
            },
            bas { append("Viele Raupen von Schmetterlingen fressen Brennnesseln.") },
            bas { append("Menschen nutzen die Blätter für Tee.") }
        ),
        listOf(
            "Suche Brennnesseln am Weg-Rand oder am Zaun."
        ),
        imageResourceIdSq = R.drawable.brennnessel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.brennnessel_pan,
                author = "Krzysztof Ziarnek Kenraiz",
                url = "https://commons.wikimedia.org/wiki/File:Urtica_urens_kz1.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Kenraiz".toUri()
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        5, "Klee", Gender.MASCULINE,
        listOf(
            bas { append("Klee ist eine Pflanze.") },
            bas { append("Er hat meist 3 Blätter.") },
            bas { append("Die Blüten sind weiß oder rosa.") },
            bas { append("Es gibt meistens sehr viel Klee an einem Ort.") },
            bas { append("Er gibt Nahrung für viele Hummeln.") },
            bas { append("Viele Tiere fressen Klee.") },
            bas { append("Klee mit 4 Blättern soll Glück bringen.") }
        ),
        listOf(
            "Suche Klee auf einer Wiese, im Rasen oder am Weg-Rand."
        ),
        imageResourceIdSq = R.drawable.klee_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.klee_pan,
                author = "Algirdas",
                url = "https://commons.wikimedia.org/wiki/File:Trifolium_repens1.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://lt.wikipedia.org/wiki/Naudotojas:Algirdas".toUri()
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        6, "Distel", Gender.FEMININE,
        listOf(
            bas { append("Disteln sind Pflanzen.") },
            bas { append("Sie haben einen runden Blüten-Kopf.") },
            bas { append("Er ist lila oder rosa.") },
            bas { append("Die Blätter haben spitze Stacheln.") },
            bas { append("Sie geben Nahrung für viele Hummeln und Schmetterlinge.") },
            bas { append("Vögel fressen die Samen.") }
        ),
        listOf(
            "Suche Disteln auf einer sonnigen Wiese."
        ),
        imageResourceIdSq = R.drawable.kratzdistel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.kratzdistel_pan,
                author = "Ivar Leidus",
                url = "https://commons.wikimedia.org/wiki/File:Cirsium_arvense_-_p%C3%B5ldohakas.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Iifar".toUri()
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        7, "Ahorn", Gender.MASCULINE,
        listOf(
            bas { append("Der Ahorn ist ein Baum.") },
            bas { append("Seine Blätter haben 5 Spitzen.") },
            bas { append("Sie sehen fast wie eine Hand aus.") },
            bas { append("Die Früchte haben zwei Flügel.") },
            bas { append("Sie drehen sich beim Fallen durch die Luft.") },
            bas { append("Im Herbst sind die Blätter gelb oder rot.") },
            bas { append("Er gibt im Frühling vielen Insekten Nahrung.") },
            bas { append("Es gibt verschiedene Ahorn Bäume.") }
        ),
        listOf(
            "Suche einen Ahorn im Park oder am Straßenrand."
        ),
        imageResourceIdSq = R.drawable.feldahorn_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.feldahorn_pan,
                author = "Alice Kracht",
                url = null,
                license = "CC BY-SA 4.0",
                authorUrl = null
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        8, "Meise", Gender.FEMININE,
        listOf(
            bas { append("Meisen sind kleine Vögel.") },
            bas { append("Sie hüpfen schnell durch Bäume und Sträucher.") },
            bas { append("Sie können mit dem Kopf nach unten an Ästen hängen.") },
            bas { append("Sie haben einen kurzen Schnabel.") },
            bas { append("Im Frühling füttern sie ihre Jungen mit Raupen.") }
        ),
        listOf(
            "Schau in Bäume und Sträucher.",
            "Höre auf ihren Gesang."
        ),
        imageResourceIdSq = R.drawable.blaumeise_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.blaumeise_pan,
                author = "Francis Franklin",
                url = "https://commons.wikimedia.org/wiki/File:Eurasian_blue_tit_Lancashire.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Baresi_franco".toUri()
            )
        ),
        audioAsset = AudioAsset(
            "asset:///bird_e6dc8d1f_631fc92e15.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://naturblick.museumfuernaturkunde.berlin/species/portrait/29132".toUri(),
            null
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        9, "Eiche", Gender.FEMININE,
        listOf(
            bas { append("Die Eiche ist ein großer Baum.") },
            bas { append("Ihre Blätter haben runde Ausbuchtungen.") },
            bas { append("Die Früchte heißen Eicheln.") },
            bas { append("Die Eicheln reifen im September und Oktober.") },
            bas { append("Viele Tiere suchen Eicheln als Nahrung. ") },
            bas { append("Alte Eichen bieten vielen Tieren einen Lebens-Raum.") },
            bas { append("Manche Eichen werden über 500 Jahre alt.") },
            bas { append("Es gibt verschiedene Eichen.") }
        ),
        listOf(
            "Suche in Parks und an Waldrändern."
        ),
        imageResourceIdSq = R.drawable.eiche_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.eiche_pan,
                author = "Nikanos",
                url = "https://commons.wikimedia.org/wiki/File:Quercus_Robur_031.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.stieleiche_baum_pan,
                author = "Jean-Pol GRANDMONT",
                url = "https://commons.wikimedia.org/wiki/File:Quercus_robur_JPG_(d1).jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.roteiche_crop_pan,
                author = "Botaurus",
                url = "https://commons.wikimedia.org/wiki/File:Quercus-rubra-fruits-11-10-2007-080.jpg".toUri(),
                license = "PD",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.stieleiche_jung_pan,
                author = "Dimìtar Nàydenov",
                url = "https://commons.wikimedia.org/wiki/File:%D0%9E%D0%B1%D0%B8%D0%BA%D0%BD%D0%BE%D0%B2%D0%B5%D0%BD_%D0%B4%D1%8A%D0%B1_-_%D1%84%D0%B8%D0%B4%D0%B0%D0%BD%D0%BA%D0%B0.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null
            )
        ),
        audioAsset = null,
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        10, "Wanze", Gender.FEMININE,
        listOf(
            bas { append("Die Wanze ist ein kleines Tier mit sechs Beinen.") },
            bas { append("Es gibt verschiedene Wanzen.") },
            bas { append("Viele haben einen breiten, flachen Körper.") },
            bas { append("Es gibt Wanzen in vielen Farben.") },
            bas { append("Manche sind grün, andere braun oder rot-schwarz.") },
            bas { append("Wanzen sind Insekten.") },
            bas { append("Viele Wanzen saugen Pflanzensaft.") },
            bas { append("Manche Wanzen können einen starken Geruch abgeben.") },
            bas { append("So schützen sie sich vor Feinden.") }
        ),
        listOf(
            "Viele Wanzen suchen im Herbst einen Platz für den Winter.",
            "Sie verstecken sich zum Beispiel unter Laub, in Ritzen oder unter Baumrinde.",
            "Schau vorsichtig unter Blätter.",
            "Lass Verstecke danach wieder so liegen, wie du sie gefunden hast.",
            "Die roten Feuerwanzen findet man manchmal in großen Gruppen."
        ),
        imageResourceIdSq = R.drawable.wanze_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.wanze_pan,
                author = "André Karwath",
                url = "https://commons.wikimedia.org/wiki/File:Pyrrhocoris_apterus_(aka).jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Aka".toUri()
            )
        ),
        audioAsset = null,
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        11, "Nacktschnecke", Gender.FEMININE,
        listOf(
            bas { append("Es gibt verschiedene Nacktschnecken.") },
            bas { append("Nacktschnecken haben kein sichtbares Schneckenhaus.") },
            bas { append("Ihr Körper ist weich und länglich.") },
            bas { append("Sie bewegen sich langsam auf einer Schleimspur fort.") },
            bas { append("Auf ihrem Kopf sitzen Fühler.") },
            bas { append("Mit den oberen Fühlern können sie sehen und fühlen.") },
            bas { append("Ihr Schleim hilft ihnen, über den Boden zu gleiten.") },
            bas { append("Nach Regen sind Nacktschnecken oft besonders aktiv.") }
        ),
        listOf(
            "Suche am besten morgens oder nach Regen.",
            "Auf dem Boden oder auf Blättern können glänzende Schleimspuren zu sehen sein.",
            "Schau auf feuchtem Laub, unter Büschen und an morschem Holz.",
            "Bei Trockenheit verstecken sie sich."
        ),
        imageResourceIdSq = R.drawable.schnecke_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.schnecke_pan,
                author = "Aiwok",
                url = "https://commons.wikimedia.org/wiki/File:Arion_vulgaris_1.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Aiwok".toUri()
            )
        ),
        audioAsset = null,
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        12, "Gans", Gender.FEMININE,
        listOf(
            bas { append("Die Gans ist ein großer Vogel mit einem langen Hals und kräftigem Körper.") },
            bas { append("Sie hat Schwimmhäute zwischen den Zehen.") },
            bas { append("Damit kann sie gut schwimmen.") },
            bas { append("Es gibt verschiedene Gänse.") },
            bas { append("Viele Wildgänse leben an Seen, Flüssen und auf Wiesen.") },
            bas { append("Viele Gänse ziehen im Herbst in wärmere Gegenden.") },
            bas { append("Manche Gänse kommen aus dem Norden zu uns.") },
            bas { append("Sie ruhen sich hier aus und fressen.") },
            bas { append("Andere Gänse bleiben das ganze Jahr über in der Gegend.") },
            bas { append("Auf ihrem Flug rufen sie laut.") }
        ),
        listOf(
            "Schau an Seen, Teichen und auf großen Wiesen.",
            "Im Herbst sieht man manchmal große Gruppen auf Wiesen und Feldern.",
            "Höre in den Himmel: Oft hörst du die Gänse, bevor du sie siehst.",
            "Oft fliegen sie in einer V-Form.",
            "So kann man sie am Himmel gut erkennen."
        ),
        imageResourceIdSq = R.drawable.gans_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.gans_pan,
                author = "Acabashi",
                url = "https://commons.wikimedia.org/wiki/File:%27Anser_anser%27_Greylag_goose_in_Lordship_Recreation_Ground_Haringey_London_England_1.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Acabashi".toUri()
            )
        ),
        season = Season.AUTUMN,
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
        13, "Weide", Gender.FEMININE,
        listOf(
            bas { append("Weiden sind Bäume oder Sträucher.") },
            bas { append("Es gibt verschiedene Weiden.") },
            bas { append("Viele Weiden wachsen an Flüssen, Bächen und Seen.") },
            bas { append("Ihre Zweige sind oft lang und biegsam.") },
            bas { append("Die Blätter sind bei vielen Arten schmal und länglich.") },
            bas { append("Im Herbst werden die Blätter gelb und fallen ab.") },
            bas { append("Einige Schmetterlings-Raupen fressen Weidenblätter.") },
            bas { append("Andere Tiere nutzen die Zweige als Versteck.") }
        ),
        listOf(
            "Suche an Ufern, in Parks und auf feuchten Wiesen."
        ),
        imageResourceIdSq = R.drawable.weide_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.weide_pan,
                author = "Liné1",
                url = "https://commons.wikimedia.org/wiki/File:Salix_alba_%27Tristis%27_02_by_Line1.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Lin%C3%A91".toUri()
            ),
            SpeciesImage(
                resourceId = R.drawable.silberweide_leaf_pan,
                author = "Alice Kracht",
                url = null,
                license = "CC BY-SA 4.0",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.silberweide_crop_pan,
                author = "Alice Kracht",
                url = null,
                license = "CC BY-SA 4.0",
                authorUrl = null
            )
        ),
        audioAsset = null,
        season = Season.AUTUMN
    ),
    // SCHWER
    SpeciesEntry(
        14, "Walnuss", Gender.FEMININE,
        listOf(
            bas { append("Der Walnussbaum ist groß.") },
            bas { append("Seine Blätter bestehen aus mehreren kleinen Blättern.") },
            bas { append("Wenn du ein Blatt vorsichtig zwischen den Fingern reibst, riecht es kräftig.") },
            bas { append("Die Walnüsse reifen meistens im September und Oktober.") },
            bas { append("Ihre äußere Hülle ist zuerst grün.") },
            bas { append("Später wird sie braun und platzt auf.") },
            bas { append("Dann fällt die Walnuss heraus.") },
            bas { append("Ein Walnussbaum kann bis zu 200 Jahre alt werden.") }
        ),
        listOf(
            "Suche in Gärten und Parks.",
            "Schau nach großen Bäumen und ihren Früchten.",
            "Walnussbäume stehen nicht überall."
        ),
        imageResourceIdSq = R.drawable.walnuss_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.walnuss_pan,
                author = "Rasbak",
                url = "https://commons.wikimedia.org/wiki/File:Juglans_regia_Broadview.jpg".toUri(),
                license = "GFDL 1.2",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Rasbak".toUri()
            ),
            SpeciesImage(
                resourceId = R.drawable.walnuss_crop_pan,
                author = "Böhringer Friedrich",
                url = "https://commons.wikimedia.org/wiki/File:Juglans_regia_Echte_Walnussfrucht_1.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.walnuss_leaf_pan,
                author = "Alice Kracht",
                url = null,
                license = "CC BY-SA 4.0",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.walnuss_seed_pan,
                author = "Kruczy89",
                url = "https://commons.wikimedia.org/wiki/File:Juglans_regia_-_male_inflorescences.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null
            )
        ),
        audioAsset = null,
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        15, "Rosskastanie", Gender.FEMININE,
        listOf(
            bas { append("Die Rosskastanie ist ein großer Baum.") },
            bas { append("Ihre Blätter sind groß.") },
            bas { append("Ein Blatt besteht aus mehreren kleineren Teilen.") },
            bas { append("Im Herbst fallen braune Kastanien auf den Boden.") },
            bas { append("Sie stecken zuerst in einer grünen Hülle mit Stacheln.") },
            bas { append("Die Früchte reifen meistens im September und Oktober.") },
            bas { append("Man kann die Kastanien nicht essen.") }
        ),
        listOf(
            "Suche in Parks und auf Spiel-Plätzen.",
            "Ohne Früchte kann es schwieriger sein, den Baum zu erkennen."
        ),
        imageResourceIdSq = R.drawable.kastanie_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.kastanie_pan,
                author = "Alice Kracht",
                url = null,
                license = "CC BY-SA 4.0",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.rosskastanie_leaf_pan,
                author = "Alina Zienowicz Ala z",
                url = "https://commons.wikimedia.org/wiki/File:Kasztan_oo003.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null
            ),
            SpeciesImage(
                resourceId = R.drawable.rosskastanie_crop_pan,
                author = "Solipsist",
                url = "https://commons.wikimedia.org/wiki/File:Aesculus_hippocastanum_fruit_(jha).jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = null
            )
        ),
        audioAsset = null,
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        16, "Rotkehlchen", Gender.FEMININE,
        listOf(
            bas { append("Das Rotkehlchen ist ein kleiner Vogel.") },
            bas { append("Seine Brust und seine Kehle sind orange-rot.") },
            bas { append("Sein Rücken ist braun. Sein Bauch ist hell.") },
            bas { append("Sie fressen kleine Tiere.") },
            bas { append("Dazu gehören Insekten, Spinnen, Würmer und Schnecken.") },
            bas { append("Einige Rotkehlchen ziehen im Herbst in wärmere Gebiete.") },
            bas { append("Andere bleiben hier.") },
            bas { append("Ihr Gesang ist fast das ganze Jahr zu hören.") },
            bas { append("Manchmal singen sie sogar nachts.") },
            bas { append("Das passiert besonders oft in der Nähe von Straßen-Laternen.") }
        ),
        listOf(
            "Suche in Gärten, Parks und auf Friedhöfen.",
            "Bleib ruhig stehen und lausche.",
            "Du kannst das Rotkehlchen oft hören, bevor du es siehst.",
            "Besonders nach Regen kann das Rotkehlchen gut zu hören sein.",
            "Es hüpft auf dem Boden und sucht zwischen den Blättern nach Nahrung.",
            "Manchmal siehst du es in einer Hecke sitzen."
        ),
        imageResourceIdSq = R.drawable.rotkehlchen_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.rotkehlchen_pan,
                author = "Diego Delso",
                url = "https://commons.wikimedia.org/wiki/File:Petirrojo_europeo_(Erithacus_rubecula),_Tierpark_Hellabrunn,_M%C3%BAnich,_Alemania,_2012-06-17,_DD_01.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://www.wikidata.org/wiki/Q28147777".toUri()
            )
        ),
        audioAsset = AudioAsset(
            "asset:///rotkehlchen.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        17, "Eichhörnchen", Gender.NEUTRUM,
        listOf(
            bas { append("Das Eichhörnchen hat einen langen, buschigen Schwanz.") },
            bas { append("Sein Fell kann rot, braun oder fast schwarz sein.") },
            bas { append("Sein Bauch ist weiß oder cremefarben.") },
            bas { append("Im Herbst sammelt es Nüsse und Samen.") },
            bas { append("Es versteckt einen Teil seiner Nahrung im Boden.") },
            bas { append("So hat es im Winter etwas zu fressen.") },
            bas { append("Manche versteckten Samen wachsen später zu neuen Pflanzen.") },
            bas { append("Ihre Zähne wachsen das ganze Leben lang.") },
            bas { append("Deshalb müssen sie regelmäßig harte Nahrung nagen.") }
        ),
        listOf(
            "Suche in Parks mit vielen Bäumen.",
            "Schau auf die Baum-Stämme und in die Äste.",
            "Bleib eine Weile ruhig stehen.",
            "Du kannst auch angeknabberte Nüsse finde",
            "Du kannst kleine Pfoten-Abdrücke im feuchten Boden sehen.",
            "Hoch oben in Bäumen gibt es manchmal ein rundes Nest.",
            "Es heißt Kobel."
        ),
        imageResourceIdSq = R.drawable.eichhoernchen_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.eichhoernchen_pan,
                author = "Petra Taenzer",
                url = "https://commons.wikimedia.org/wiki/File:Eichh%C3%B6rnchen_(132716067).jpeg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://500px.com/p/PetraTaenzer".toUri()
            )
        ),
        audioAsset = AudioAsset(
            "asset:///eichhoernchen.mp3".toUri(),
            "Keckern",
            "CC BY-SA 3.0",
            "Gnensch",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        18, "Rotfuchs", Gender.FEMININE,
        listOf(
            bas { append("Der Rotfuchs hat meistens rotbraunes Fell.") },
            bas { append("Sein Bauch ist heller.") },
            bas { append("Sein Schwanz ist lang und buschig.") },
            bas { append("Die Spitze ist oft weiß.") },
            bas { append("Füchse leben auch in Städten.") },
            bas { append("Sie finden Nahrung und Verstecke in Gärten, Parks und auf Friedhöfen.") },
            bas { append("Sie fressen zum Beispiel kleine Tiere und Regenwürmer.") },
            bas { append("Ein Rotfuchs kann ungefähr 40 verschiedene Laute machen.") },
            bas { append("Manche Laute klingen wie ein heiserer Schrei.") },
            bas { append("Andere klingen wie Hunde-Bellen.") }
        ),
        listOf(
            "Suche früh am Morgen oder am Abend in ruhigen Parks.",
            "Füchse sind vorsichtig und oft schnell wieder weg.",
            "Ihre Spuren zu finden ist manchmal leichter.",
            "Im weichen Boden kannst du Pfoten-Abdrücke finden.",
            "Oft liegen sie fast wie an einer Schnur hintereinander.",
            "Die Spuren können auch von einem Hund stammen."
        ),
        imageResourceIdSq = R.drawable.fuchs_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.fuchs_pan,
                author = "Martin Mecnarowski",
                url = "https://commons.wikimedia.org/wiki/File:Vulpes_vulpes_1_%28Martin_Mecnarowski%29.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Trachemys~commonswiki/Martin_Mecnarowski".toUri()
            )
        ),
        audioAsset = AudioAsset(
            "asset:///fuchs.mp3".toUri(),
            "Fuchsruf",
            "CC BY-SA 3.0",
            "Gnensch",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        19, "Igel", Gender.MASCULINE,
        listOf(
            bas { append("Der Igel hat viele harte Stacheln.") },
            bas { append("Die Stacheln sind auf seinem Rücken und auf seinem Kopf.") },
            bas { append("Die Stacheln sind besondere Haare.") },
            bas { append("Bei Gefahr rollt der Igel sich zu einer Kugel zusammen.") },
            bas { append("Im Herbst sucht der Igel einen sicheren Platz für den Winter.") },
            bas { append("Von Oktober bis März macht er meistens Winterschlaf.") },
            bas { append("Igel schlafen in Laub-Haufen.") },
            bas { append("Ein Laub-Haufen ist aber kein Beweis dafür, dass dort ein Igel lebt.") },
            bas { append("Lass Laub-Haufen liegen und störe sie nicht.") }
        ),
        listOf(
            "Igel sind nachts unterwegs.",
            "Oft sieht man sie nicht.",
            "Suche deshalb auch nach ihren Spuren.",
            "Du findest vielleicht kleine Pfoten-Abdrücke im feuchten Boden."
        ),
        imageResourceIdSq = R.drawable.igel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.igel_pan,
                author = "Jörg Hempel",
                url = "https://commons.wikimedia.org/wiki/File:Erinaceus_europaeus_LC0119.jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:LC-de".toUri()
            )
        ),
        audioAsset = AudioAsset(
            "asset:///igel.mp3".toUri(),
            "Schnaufen und Boxen",
            "CC BY-SA 3.0",
            "Tembrock",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        ),
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        20, "Amsel", Gender.FEMININE,
        listOf(
            bas { append("Das Männchen ist schwarz und hat einen gelben Schnabel.") },
            bas { append("Das Weibchen ist braun.") },
            bas { append("Amseln hüpfen oft über den Boden.") },
            bas { append("Dort suchen sie nach Futter.") },
            bas { append("Sie fressen Würmer, Insekten und Beeren.") },
            bas { append("Junge Amseln sehen anders aus als ihre Eltern.") },
            bas { append("Sie haben braune Federn mit hellen Flecken.") },
            bas { append("Amseln erkennen gute Futterplätze. Sie suchen oft an denselben Stellen nach Würmern.") }
        ),
        listOf(
            "Suche im Garten oder Park.",
            "Amseln leben oft in der Nähe von Menschen. Man kann sie gut hören und sehen."
        ),
        imageResourceIdSq = R.drawable.amsel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.amsel_pan,
                author = "Romate",
                url = "https://commons.wikimedia.org/wiki/File:Amsel_weiblich_g.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Romate".toUri()
            )
        ),
        season = Season.SUMMER,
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
        21, "Teichfrosch", Gender.MASCULINE,
        listOf(
            bas { append("Er ist meistens grün und hat dunkle Flecken auf dem Rücken.") },
            bas { append("Er hat lange Hinterbeine.") },
            bas { append("Damit kann er weit springen.") },
            bas { append("Seine Füße helfen ihm beim Schwimmen.") },
            bas { append("Bei Gefahr springt er schnell ins Wasser.") },
            bas { append("Teichfrösche fressen Insekten und andere kleine Tiere.") },
            bas { append("Die Männchen quaken und rufen im Sommer die Weibchen.") }
        ),
        listOf(
            "Suche an Teichen und Seen.",
            "Oft hört man den Frosch zuerst.",
            "Zwischen den Pflanzen ist er gut versteckt."
        ),
        imageResourceIdSq = R.drawable.teichfrosch_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.teichfrosch_pan,
                author = "Grand-Duc, Niabot",
                url = "https://commons.wikimedia.org/wiki/File:Rana_esculenta_on_Nymphaea_edit.JPG".toUri(),
                license = "CC BY 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Grand-Duc".toUri()
            )
        ),
        season = Season.SUMMER,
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
        22, "Tagpfauenauge", Gender.NEUTRUM,
        listOf(
            bas { append("Das Tagpfauenauge ist ein auffälliger Schmetterling.") },
            bas { append("Seine Flügel sind orange, braun und schwarz.") },
            bas { append("Auf jedem Flügel hat es einen großen Fleck.") },
            bas { append("Der Fleck sieht wie ein Auge aus.") },
            bas { append("Bei Gefahr öffnet es schnell seine Flügel.") },
            bas { append("Die großen Augen-Flecken können Feinde erschrecken.") },
            bas { append("Seine Raupen fressen Brennnesselblätter.") },
            bas { append("Es überwintert an geschützten Orten.") }
        ),
        listOf(
            "Es fliegt im Sommer durch Gärten, über Wiesen und an Wegrändern.",
            "Suche an sonnigen Stellen mit vielen Blüten.",
            "Nicht immer hat man Glück einen zu sehen."
        ),
        imageResourceIdSq = R.drawable.tagpfauenauge_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.tagpfauenauge_pan,
                author = "Andreas Eichler",
                url = "https://commons.wikimedia.org/wiki/File:2014.04.12.-10-Kirschgartshaeuser_Schlaege_Mannheim-Tagpfauenauge.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Hockei".toUri()
            )
        ),
        season = Season.SUMMER,
        isDifficult = true
    )
).sortedBy { it.name }