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
    FEMININE("die", "die", "eine", "eine")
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
        season = listOf(Season.SUMMER),
        isDifficult = true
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
        season = listOf(Season.SUMMER),
        isDifficult = true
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
        season = listOf(Season.SUMMER),
        isDifficult = true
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
        9, "Gemeine Hainbuche", Gender.FEMININE, buildAnnotatedString {
            appendLine("Die Hainbuche ist ein Laubbaum.")
            appendLine("Die Hainbuche kann eine Höhe von 30 m erreichen.")
            appendLine("Die Rinde ist grau, glatt und netzartig gemustert.")
            appendLine("Im Herbst verfärben sich die Blätter")
            append("und fallen dann schließlich ab.")
        }, buildString {
            append("Schau im Wald.")
        },
        imageResourceIdSq = R.drawable.buche_sq,
        imageResourceIdPan = R.drawable.buche_pan,
        imageAuthor = "Willow",
        imageUrl = "https://commons.wikimedia.org/wiki/File:Carpinus_betulus_-_Hunsr%C3%BCck_001.jpg".toUri(),
        imageLicense = "CC BY-SA 3.0",
        imageAuthorUrl = null,
        audioAsset = null,
        season = listOf(Season.AUTUMN)
    )
).sortedBy { it.name }