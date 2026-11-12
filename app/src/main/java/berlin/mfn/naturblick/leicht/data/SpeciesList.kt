/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import android.net.Uri
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.text.AnnotatedString
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.ui.bas
import berlin.mfn.naturblick.leicht.ui.boldAppend
import berlin.mfn.naturblick.leicht.ui.text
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
    val indefiniteAccusative: String
) {
    MASCULINE("der", "den", "einen"),
    FEMININE("die", "die", "eine"),
    NEUTRUM("das", "das", "ein")
}

data class Copyright(
    val license: String,
    val author: String,
    val url: String,
    val authorUrl: String?
)

data class SpeciesImage(
    val resourceId: Int,
    val license: String,
    val author: String,
    val url: Uri,
    val authorUrl: Uri?,
    val caption: String? = null,
    val alignment: Alignment = Alignment.Center
) {
    val copyright: Copyright
        get() = Copyright(
            license,
            author,
            url.toString(),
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
    val indefiniteArticleAccusative = gender.indefiniteAccusative
}


val speciesList = listOf(
    SpeciesEntry(
        23, "Ameise", Gender.FEMININE,
        listOf(
            text("Es gibt verschiedene Ameisen-Arten."),
            text("Ameisen haben 6 Beine."),
            text("Sie sind Insekten."),
            text("Ihr Körper besteht aus 3 Teilen."),
            text("Sie haben 2 Fühler am Kopf."),
            text("Mit den Fühlern können sie riechen und fühlen."),
            text("Viele Ameisen leben in großen Gruppen zusammen."),
            text("Eine solche Gruppe heißt Ameisen-Staat."),
            text("Oft laufen viele Ameisen hintereinander."),
            text("So entstehen richtige Ameisen-Straßen.")
        ),
        listOf(
            "An warmen Tagen sind besonders viele Ameisen unterwegs.",
            "Suche auf Wegen, an Bäumen und auf dem Boden."
        ),
        imageResourceIdSq = R.drawable.ameise_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.ameise_1,
                author = "Richard Bartz",
                url = "https://commons.wikimedia.org/wiki/File:Camponotus_sideview_2.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Makro_Freak".toUri(),
                caption = "Holzameise"
            ),
            SpeciesImage(
                resourceId = R.drawable.ameise_2,
                author = "Gary Alpert",
                url = "https://commons.wikimedia.org/wiki/File:Myrmica-rubra-workers.jpg".toUri(),
                license = "CC BY 2.5",
                authorUrl = "https://en.wikipedia.org/wiki/User:Gary_Alpert".toUri(),
                caption = "Rote Gartenameise"
            )
        ),
        season = Season.SPRING
    ),
    SpeciesEntry(
        24, "Regenwürmer", Gender.MASCULINE,
        listOf(
            text("Es gibt verschiedene Regenwürmer-Arten."),
            bas {
                appendLineWithBold("Regenwürmer haben", "keine", "Beine")
            },
            text("Ihr Körper besteht aus vielen kleinen Ringen."),
            text("Sie leben im Boden."),
            text("Sie fressen abgestorbene Pflanzen."),
            text("Sie lockern die Erde auf."),
            text("Das ist gut für viele Pflanzen."),
            text("Regenwürmer brauchen Feuchtigkeit."),
            text("Bei Trockenheit kriechen sie tiefer in den Boden.")
        ),
        listOf(
            "Suche nach Regen auf Wegen und auf feuchter Erde.",
            "Manchmal liegen kleine Erd-Häufchen auf dem Boden.",
            "Sie können von Regenwürmern stammen."
        ),
        imageResourceIdSq = R.drawable.regenwurm_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.regenwurm_1,
                author = "James S.W., Porco D., Decaëns T., Richard B., Rougerie R., Erséus C.",
                url = "https://commons.wikimedia.org/wiki/File:Lumbricus_herculeus_(left)_and_Lumbricus_terrestris_(right).png".toUri(),
                license = "CC BY 4.0",
                authorUrl = null,
                caption = "Auf dem Bild sind 2 verschiedene Regenwurm-Arten."
            )
        ),
        season = Season.SPRING
    ),
    SpeciesEntry(
        25, "Gehäuse-Schnecke", Gender.FEMININE,
        listOf(
            text("Gehäuse-Schnecken haben auf ihrem Rücken ein Haus."),
            text("Es gibt verschiedene Gehäuse-Schnecken."),
            text("Manche haben ein braunes Haus."),
            text("Andere haben ein gelbes Haus oder dunkle Streifen."),
            text("Bei Gefahr ziehen sie sich in ihr Haus zurück."),
            text("Gehäuse-Schnecken haben einen weichen Körper."),
            text("Auf ihrem Kopf sind 4 Fühler."),
            text("Mit den oberen Fühlern können viele Gehäuse-Schnecken sehen."),
            text("Schnecken bewegen sich auf einer Schleimspur fort."),
            text("Der Schleim hilft ihnen beim Kriechen.")
        ),
        listOf(
            "Suche nach Regen oder am frühen Morgen.",
            "Schau auf feuchtem Boden und an Pflanzen.",
            "Manchmal findest du leere Schnecken-Häuser."
        ),
        imageResourceIdSq = R.drawable.gehaeuseschnecke_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.gehaeuseschnecke_1,
                author = "Arnstein Rønning",
                url = "https://commons.wikimedia.org/wiki/File:Cepaea_hortensis.JPG".toUri(),
                license = "CC BY 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Eaglestein".toUri(),
                caption = "Garten-Bänderschnecke"
            ),
            SpeciesImage(
                resourceId = R.drawable.gehaeuseschnecke_2,
                author = "Jürgen Schoner",
                url = "https://commons.wikimedia.org/wiki/File:Grapevinesnail_01.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://de.wikipedia.org/wiki/User:Heliodor".toUri(),
                caption = "Weinbergschnecke"
            ),
            SpeciesImage(
                resourceId = R.drawable.gehaeuseschnecke_3,
                author = "Francisco Welter Schultes",
                url = "https://commons.wikimedia.org/wiki/File:Ena_montana.jpg".toUri(),
                license = "Gemeinfrei",
                authorUrl = "http://www.animalbase.uni-goettingen.de/zooweb/servlet/AnimalBase/home/collaborator?id=7".toUri(),
                alignment = BiasAlignment(-0.8f, 0f),
                caption = "Berg-Turmschnecke"
            )
        ),
        season = Season.SPRING
    ),
    SpeciesEntry(
        26, "Assel", Gender.FEMININE,
        listOf(
            text("Es gibt verschiedene Asseln."),
            text("Ihr Körper ist flach und länglich."),
            text("Auf dem Rücken haben sie einen harten Panzer."),
            text("Der Panzer besteht aus mehreren Teilen."),
            text("Asseln haben 14 Beine."),
            text("Viele Asseln sind grau oder braun."),
            text("Manche Asseln können sich bei Gefahr zu einer Kugel zusammenrollen."),
            text("Asseln mögen feuchte und dunkle Orte."),
            text("Sie fressen abgestorbene Pflanzen."),
            text("So helfen sie dabei, alte Blätter zu zersetzen."),
            text("Asseln gehören zu den Krebs-Tieren.")
        ),
        listOf(
            "Suche unter feuchtem Laub und an morschem Holz.",
            "Auch unter Steinen können Asseln leben."
        ),
        imageResourceIdSq = R.drawable.assel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.assel_1,
                author = "Arnim Littek",
                url = "https://commons.wikimedia.org/wiki/File:Porcellio_scaber_102014894.jpg".toUri(),
                license = "CC BY 4.0",
                authorUrl = "https://www.inaturalist.org/users/59241".toUri(),
                caption = "Kellerassel"
            )
        ),
        season = Season.SPRING
    ),
    SpeciesEntry(
        27, "Schwalbe", Gender.FEMININE,
        listOf(
            text("Schwalben sind kleine Vögel."),
            text("Sie haben lange, schmale Flügel."),
            text("Damit können sie schnell fliegen."),
            text("Es gibt verschiedene Schwalben-Arten."),
            text("Viele Schwalben haben einen gegabelten Schwanz."),
            text("Schwalben fangen kleine Insekten in der Luft."),
            text("Oft fliegen sie dicht über Wiesen oder Wasser."),
            text("Viele Schwalben sind im Winter in Afrika."),
            text("Im Frühling kommen sie nach Deutschland zurück."),
            text("Dann bauen sie ihre Nester."),
            text("Manche Schwalben bauen ihre Nester aus Lehm."),
            text("Die Nester hängen oft an Gebäuden.")
        ),
        listOf(
            "Schwalben fliegen oft schnell hin und her.",
            "Manchmal fliegen sie dicht über dem Boden.",
            "An Gebäuden kannst du ihre Nester sehen."
        ),
        imageResourceIdSq = R.drawable.schwalbe_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.schwalbe_1,
                author = "Andreas Trepte",
                url = "https://commons.wikimedia.org/wiki/File:Mehlschwalbe_Delichon_urbicum.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "http://photo-natur.de".toUri(),
                caption = "Mehlschwalbe"
            ),
            SpeciesImage(
                resourceId = R.drawable.schwalbe_2,
                author = "Andreas Trepte",
                url = "https://commons.wikimedia.org/wiki/File:Rauchschwalbe_Hirundo_rustica.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "http://photo-natur.de".toUri(),
                caption = "Rauchschwalbe"
            )
        ),
        season = Season.SPRING,
        audioAsset = AudioAsset(
            "asset:///schwalbe.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Dr. Karl Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        37, "Gänseblümchen", Gender.NEUTRUM,
        listOf(
            text("Das Gänseblümchen ist eine kleine Pflanze."),
            text("Es wächst auf Wiesen."),
            text("Die Mitte der Blüte ist gelb."),
            text("Außen sind viele weiße Blüten-Blätter."),
            text("Manchmal sind die Spitzen rosa."),
            text("Die grünen Blätter wachsen dicht am Boden."),
            text("Sie bilden einen kleinen Kreis."),
            text("Das nennt man Blatt-Rosette."),
            text("An sonnigen Tagen öffnen sich die Blüten."),
            text("Bei Dunkelheit und Regen schließen sie sich häufig."),
            text("Gänseblümchen bieten Insekten Nahrung.")
        ),
        listOf(
            "Suche auf Wiesen, im Rasen und in Parks.",
            "Gänseblümchen wachsen oft in großen Gruppen."
        ),
        imageResourceIdSq = R.drawable.gaensebluemchen_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.gaensebluemchen_1,
                author = "Alice Kracht",
                url = "https://species-id.net/openmedia/File:Bellis_perennis_(11).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Gänseblümchen mit weißer Blüte"
            )
        ),
        season = Season.SPRING,
        isDifficult = true
    ),
    SpeciesEntry(
        28, "Huflattich", Gender.MASCULINE,
        listOf(
            text("Der Huflattich ist eine kleine Pflanze."),
            text("Seine Blüten sind leuchtend gelb."),
            text("Sie sehen ein bisschen wie kleine Sonnen aus."),
            text("Die Blüten wachsen auf kurzen Stängeln."),
            text("Die Stängel haben kleine Schuppen."),
            text("Das Besondere ist:"),
            text("Die Blüten erscheinen vor den großen Blättern."),
            text("Erst später wachsen die Blätter."),
            text("Die Blätter sind breit."),
            text("Die Form erinnert an einen Pferde-Huf."),
            text("Daher kommt der Name Huflattich."),
            text("Insekten finden an den Blüten Nahrung.")
        ),
        listOf(
            "Huflattich blüht oft schon im März.",
            "Manchmal blüht er sogar früher.",
            "Suche an Weg-Rändern und auf Erd-Flächen.",
            "Auch an Böschungen kannst du Huflattich entdecken."
        ),
        imageResourceIdSq = R.drawable.huflattich_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.huflattich_1,
                author = "Nordschitz",
                url = "https://commons.wikimedia.org/wiki/File:Tussilago_farfara,_group_of_flowering_plants.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Mehrere Huflattich-Pflanzen mit Blüten"
            )
        ),
        season = Season.SPRING,
        isDifficult = true
    ),
    SpeciesEntry(
        29, "Star", Gender.MASCULINE,
        listOf(
            text("Der Star ist ein Vogel."),
            text("Seine Federn sehen oft schwarz aus."),
            text("Im Sonnen-Licht glänzen die Federn grün und lila."),
            text("Besonders im Winter hat er viele helle Punkte auf den Federn."),
            text("Im Frühling werden diese Punkte oft weniger auffällig."),
            text("Der Star hat einen langen, spitzen Schnabel."),
            text("Im Frühling ist der Schnabel meistens gelb."),
            text("Stare können viele verschiedene Laute machen."),
            text("Sie können sogar andere Vögel nachahmen."),
            text("Stare fressen Insekten, Würmer und Früchte."),
            text("Sie bauen ihre Nester oft in Baum-Höhlen.")
        ),
        listOf(
            "Suche auf Wiesen, in Parks und in Gärten.",
            "Stare laufen oft über den Boden."
        ),
        imageResourceIdSq = R.drawable.star_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.star_1,
                author = "Ian Stannard",
                url = "https://commons.wikimedia.org/wiki/File:Sturnus_vulgaris_-Southsea,_Portsmouth,_England-8.jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = "https://www.flickr.com/photos/44036847@N05".toUri(),
                caption = "Erwachsener Star"
            ),
            SpeciesImage(
                resourceId = R.drawable.star_2,
                author = "Garry Knight",
                url = "https://commons.wikimedia.org/wiki/File:Sturnus_vulgaris_-Kensington_Gardens,_London,_England_-juvenile-8.jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = "https://www.flickr.com/people/8176740@N05".toUri(),
                caption = "Junger Star"
            )
        ),
        season = Season.SPRING,
        isDifficult = true,
        audioAsset =
            AudioAsset(
                "asset:///star.mp3".toUri(),
                "Schwarm-Laute",
                "CC BY-SA 3.0",
                "Günter Tembrock",
                "https://suche.tierstimmenarchiv.de".toUri(),
                null
            )
    ),
    SpeciesEntry(
        30, "Bachstelze", Gender.FEMININE,
        listOf(
            text("Die Bachstelze ist ein schlanker Vogel."),
            text("Ihre Federn sind schwarz, weiß und grau."),
            text("Sie hat einen langen, schmalen Schwanz."),
            text("Den Schwanz bewegt sie oft auf und ab."),
            text("Bachstelzen laufen schnell über den Boden."),
            text("Dabei suchen sie nach kleinen Insekten."),
            text("Viele Bachstelzen sind im Winter in wärmeren Ländern."),
            text("Im Frühling kommen sie zurück."),
            text("Manche Bachstelzen bleiben auch im Winter in Deutschland.")
        ),
        listOf(
            "Suche auf Wegen, Wiesen und an Gewässern.",
            "Häufig sieht man sie auch auf Parkplätzen."
        ),
        imageResourceIdSq = R.drawable.bachstelze_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.bachstelze_1,
                author = "Andreas Trepte",
                url = "https://commons.wikimedia.org/wiki/File:Bachstelze_Motacilla_alba.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "http://foto.andreas-trepte.de".toUri(),
                caption = "Bachstelze Männchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.bachstelze_2,
                author = "Andreas Nilsson",
                url = "https://commons.wikimedia.org/wiki/File:IMG_2687_filtered.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Bachstelze Weibchen"
            )
        ),
        season = Season.SPRING,
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///bachstelze.mp3".toUri(),
            "Gesang und Flugrufe",
            "CC BY-SA 3.0",
            "Tembrock und Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        31, "Specht", Gender.MASCULINE,
        listOf(
            text("Spechte sind Vögel."),
            text("Es gibt verschiedene Specht-Arten."),
            text("Sie haben einen kräftigen Schnabel."),
            text("Damit können sie gegen Holz klopfen."),
            text("Spechte haben starke Füße mit scharfen Krallen."),
            text("So können sie gut an Bäumen klettern."),
            text("Ihr Schwanz hilft ihnen dabei."),
            text("Manche Spechte sind schwarz, weiß und rot."),
            text("Andere haben grüne Federn."),
            text("Spechte suchen an Bäumen nach Nahrung."),
            text("Sie fressen zum Beispiel Insekten und ihre Larven."),
            text("Im Winter fressen manche Spechte auch Samen und Nüsse."),
            text("Manchmal klopfen Spechte sehr schnell gegen Holz."),
            text("Das nennt man Trommeln.")
        ),
        listOf(
            "Suche in Parks und Wäldern mit alten Bäumen.",
            "Höre auf das Klopfen und Trommeln.",
            "Manchmal findest du auch Löcher in Baum-Stämmen.",
            "Diese Löcher können von Spechten stammen."
        ),
        imageResourceIdSq = R.drawable.specht_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.specht_1,
                author = "Andreas Eichler",
                url = "https://commons.wikimedia.org/wiki/File:2015.05.08.-03-Kaefertaler_Wald-Mannheim--Buntspecht-Weibchen.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Hockei".toUri(),
                caption = "Buntspecht Weibchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.specht_2,
                author = "OhWeh",
                url = "https://commons.wikimedia.org/wiki/File:Gr%C3%BCnspecht_Picus_viridis_Weibchen-006.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:OhWeh".toUri(),
                caption = "Grünspecht Weibchen"
            )
        ),
        season = Season.WINTER,
        audioAsset = AudioAsset(
            "asset:///specht.mp3".toUri(),
            "Rufe und Trommeln",
            "CC BY-SA 3.0",
            "Gnensch/Conrads",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        32, "Ente", Gender.FEMININE,
        listOf(
            text("Enten sind Vögel."),
            text("Es gibt verschiedene Enten-Arten."),
            text("Sie haben einen breiten, flachen Schnabel."),
            text("Zwischen ihren Zehen haben sie Haut."),
            text("Damit können sie gut schwimmen."),
            text("Ihr Gefieder schützt sie vor Nässe."),
            text("Manche Enten sind braun."),
            text("Andere haben grüne, blaue oder weiße Federn."),
            text("Manche Enten schlafen auf dem Wasser."),
            text("Manche Enten tauchen ganz unter Wasser."),
            text("Andere strecken nur den Kopf ins Wasser."),
            text("Dabei ragt ihr Hinter-Teil aus dem Wasser."),
            bas {
                append("Füttere Enten ")
                boldAppend("nicht")
                append(" mit Brot.")
            },
            bas {
                append("Das ist ")
                boldAppend("nicht")
                append(" gut für sie und das Gewässer.")
            }
        ),
        listOf(
            "Suche an Seen, Flüssen und Teichen.",
            "Im Winter sammeln sich Enten oft auf offenen Wasser-Flächen."
        ),
        imageResourceIdSq = R.drawable.ente_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.ente_1,
                author = "ViseMoD",
                url = "https://commons.wikimedia.org/wiki/File:Male_mallard_standing.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:ViseMoD".toUri(),
                caption = "Stockente Männchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.ente_2,
                author = "Andreas Trepte",
                url = "https://commons.wikimedia.org/wiki/File:Eurasian_teal.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "http://photo-natur.de".toUri(),
                caption = "Krickente Männchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.ente_3,
                author = "Dr. Raju Kasambe",
                url = "https://commons.wikimedia.org/wiki/File:Tufted_Duck_Aythya_fuligula_Male_by_Dr._Raju_Kasambe_DSCN9795_(17).jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Dr._Raju_Kasambe".toUri(),
                caption = "Reiherente Männchen"
            )
        ),
        season = Season.WINTER,
        audioAsset = AudioAsset(
            "asset:///ente.mp3".toUri(),
            "Schnattern",
            "CC BY-SA 3.0",
            "Günter Tembrock",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        33, "Krähe", Gender.FEMININE,
        listOf(
            text("Krähen sind Vögel."),
            text("Es gibt verschiedene Krähen-Arten."),
            text("Sie haben einen kräftigen Schnabel."),
            text("Manche Krähen sind ganz schwarz."),
            text("Andere Krähen haben einen grauen Körper."),
            text("Krähen sind sehr kluge Tiere."),
            text("Sie können sich Gesichter merken."),
            text("Sie fressen Insekten, Samen, Früchte und kleine Tiere."),
            text("Krähen können Werkzeuge benutzen."),
            text("Im Winter treffen sich viele Krähen an gemeinsamen Schlaf-Plätzen.")
        ),
        listOf(
            "Suche in Parks, auf Wiesen und auf Feldern."
        ),
        imageResourceIdSq = R.drawable.kraehe_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.kraehe_1,
                author = "Francisco M. Marzoa",
                url = "https://commons.wikimedia.org/wiki/File:CrowHelsinki.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null,
                caption = "Nebelkrähe"
            ),
            SpeciesImage(
                resourceId = R.drawable.kraehe_2,
                author = "Loz",
                url = "https://commons.wikimedia.org/wiki/File:Kr%C3%A4he_65(loz).JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Loz".toUri(),
                caption = "Rabenkrähe"
            )
        ),
        season = Season.WINTER,
        audioAsset = AudioAsset(
            "asset:///kraehe.mp3".toUri(),
            "Rufe",
            "CC BY-SA 3.0",
            "Dr. Karl Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        38, "Erle", Gender.FEMININE,
        listOf(
            text("Erlen sind Bäume."),
            text("Es gibt verschiedene Erlen-Arten."),
            text("Sie wachsen oft an Flüssen, Bächen und Seen."),
            text("Viele Erlen haben eine dunkle Rinde."),
            text("Ihre Blätter fallen im Herbst ab."),
            text("Im Winter kann man Erlen gut erkennen."),
            text("An ihren Zweigen hängen kleine dunkle Zapfen."),
            text("Sie sehen aus wie winzige Tannen-Zapfen."),
            text("Eigentlich sind es verholzte Frucht-Stände."),
            text("Darin wachsen die Samen."),
            text("Die Samen werden durch Wind und Wasser verbreitet."),
            text("An den Zweigen hängen im Winter oft auch lange Kätzchen."),
            text("Das sind die männlichen Blüten-Stände."),
            text("Im Frühling werden sie länger und geben Blüten-Staub ab.")
        ),
        listOf(
            "Suche an Flüssen, Bächen und Teichen."
        ),
        imageResourceIdSq = R.drawable.erle_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.erle_1,
                author = "Alice Kracht",
                url = "http://species-id.net/openmedia/File:Alnus_glutinosa_%289%29.JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Schwarz-Erle Blätter und Zapfen"
            ),
            SpeciesImage(
                resourceId = R.drawable.erle_2,
                author = "Nikanos",
                url = "https://commons.wikimedia.org/wiki/File:Alnus_glutinosa_003.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null,
                caption = "Schwarz-Erle Rinde"
            ),

            ),
        season = Season.WINTER
    ),
    SpeciesEntry(
        34, "Mistel", Gender.FEMININE,
        listOf(
            text("Misteln sind Pflanzen."),
            text("Sie wachsen auf den Ästen anderer Bäume."),
            text("Ihre Zweige sind grün und verzweigen sich oft wie ein Y."),
            text("Die Blätter sind länglich und fest."),
            text("Auch im Winter bleiben sie grün."),
            text("Misteln haben weiße, runde Beeren."),
            bas {
                append("Die Beeren sind für Menschen ")
                boldAppend("giftig")
            },
            text("Viele Vögel fressen die Beeren."),
            text("So helfen sie dabei, die Samen zu verbreiten."),
            text("Misteln holen Wasser und Nähr-Stoffe aus dem Baum."),
            text("Misteln brauchen Licht von der Sonne."),
            text("Mit dem Licht machen Misteln ihre Nahrung selbst.")
        ),
        listOf(
            "Suche in Parks, an Straßen und an Wald-Rändern.",
            "Schau in die Kronen von Bäumen ohne Blätter.",
            "Misteln wachsen oft weit oben.",
            "Sie sehen oft aus wie grüne Kugeln."
        ),
        imageResourceIdSq = R.drawable.mistel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.mistel_1,
                author = "H. Zell",
                url = "https://commons.wikimedia.org/wiki/File:Viscum_album_004.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Weißbeerige Mistel"
            ),
            SpeciesImage(
                resourceId = R.drawable.mistel_2,
                author = "Andrew Dunn",
                url = "https://commons.wikimedia.org/wiki/File:Mistletoe_in_White_Poplar_1.jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = "http://www.andrewdunnphoto.com/".toUri(),
                caption = "Weißbeerige Mistel"
            )
        ),
        season = Season.WINTER
    ),
    SpeciesEntry(
        20, "Amsel", Gender.FEMININE,
        listOf(
            text("Die Amsel ist ein Vogel."),
            text("Das Männchen hat schwarze Federn."),
            text("Sein Schnabel ist meistens gelb oder orange."),
            text("Um seine Augen hat er einen gelben Ring."),
            text("Das Weibchen ist braun."),
            text("Ihr Schnabel ist eher dunkel."),
            text("Amseln fressen Würmer, Insekten und Früchte."),
            text("Im Winter fressen sie oft Beeren."),
            text("Manchmal suchen sie unter Laub nach Nahrung."),
            text("Dabei werfen sie Blätter mit dem Schnabel zur Seite."),
            text("Viele Amseln bleiben das ganze Jahr in Deutschland."),
            text("Andere ziehen im Herbst in wärmere Länder.")
        ),
        listOf(
            "Suche in Gärten, Parks und auf Friedhöfen.",
            "Schau auf den Boden und unter Sträucher."
        ),
        imageResourceIdSq = R.drawable.amsel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.amsel_1,
                author = "Wald1siedel",
                url = "https://commons.wikimedia.org/wiki/File:Turdus_merula,_Common_Blackbird,_Amsel.JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Wald1siedel".toUri(),
                caption = "Amsel Männchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.amsel_pan,
                author = "Romate",
                url = "https://commons.wikimedia.org/wiki/File:Amsel_weiblich_g.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Romate".toUri(),
                caption = "Amsel Weibchen"
            )
        ),
        season = Season.WINTER,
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
        35, "Rotbuche", Gender.FEMININE,
        listOf(
            text("Die Rotbuche ist ein großer Laub-Baum."),
            text("Sie kann über 30 Meter hoch werden."),
            text("Ihre Rinde ist glatt und grau."),
            text("Daran kann man sie oft gut erkennen."),
            bas {
                appendLineWithBold("Im Winter hat die Rotbuche meistens", "keine", "Blätter mehr.")
            },
            text("Junge Rotbuchen behalten manchmal ihre braunen Blätter bis zum Frühling."),
            text("Die Knospen sind lang, schmal und spitz."),
            text("Sie sind an den Zweigen."),
            text("Im Frühling wachsen daraus neue Blätter."),
            text("Die Früchte der Rotbuche heißen Bucheckern."),
            text("Viele Tiere fressen Bucheckern."),
            text("Dazu gehören Mäuse, Eichhörnchen und Vögel."),
            text("Rotbuchen können mehrere 100 Jahre alt werden.")
        ),
        listOf(
            "Suche in Wäldern und großen Parks."
        ),
        imageResourceIdSq = R.drawable.rotbuche_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.rotbuche_2,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Fagus_sylvatica_%60purpurea_(14).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Blätter"
            ),
            SpeciesImage(
                resourceId = R.drawable.rotbuche_1,
                author = "Dominicus Johannes Bergsma",
                url = "https://commons.wikimedia.org/wiki/File:Opengebarsten_lege_vrucht_(nap)_van_beuk_(Fagus_sylvatica)_18-12-2020_(d.j.b.)_01.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Famberhorst".toUri(),
                caption = "Aufgebrochene, leere Frucht"
            )
        ),
        season = Season.WINTER,
        isDifficult = true
    ),
    SpeciesEntry(
        36, "Waldkiefer", Gender.FEMININE,
        listOf(
            text("Die Waldkiefer ist ein Nadel-Baum."),
            text("Sie bleibt das ganze Jahr grün."),
            text("Ihre Nadeln sind lang und schmal."),
            text("Immer 2 Nadeln wachsen zusammen."),
            text("Die Nadeln sind oft leicht gedreht."),
            text("Die Waldkiefer hat eine besondere Rinde."),
            text("Unten am Stamm ist sie meist grau und rissig."),
            text("Weiter oben ist sie oft orange-braun."),
            text("An den Zweigen wachsen Zapfen."),
            text("In den Zapfen entwickeln sich die Samen."),
            text("Wenn die Zapfen trocken sind, öffnen sie sich."),
            text("Dann können die Samen herausfallen."),
            text("Die Samen haben kleine Flügel."),
            text("So kann der Wind sie verbreiten."),
            text("Waldkiefern können mehrere 100 Jahre alt werden.")
        ),
        listOf(
            "Suche in Wäldern, Parks und auf sandigen Böden."
        ),
        imageResourceIdSq = R.drawable.waldkiefer_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.waldkiefer_1,
                author = "Ramin Nakisa",
                url = "https://commons.wikimedia.org/wiki/File:PinusSylvestris.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://en.wikipedia.org/wiki/User:Ramin_Nakisa".toUri(),
                caption = "Waldkiefer"
            ),
            SpeciesImage(
                resourceId = R.drawable.waldkiefer_2,
                author = "Hans Kadereit",
                url = "https://commons.wikimedia.org/wiki/File:Kieferbl%C3%BCte.JPG".toUri(),
                license = "GFDL 1.3",
                authorUrl = "https://de.wikipedia.org/wiki/Benutzer:Hans_Kadereit".toUri(),
                caption = "Blüte"
            )
        ),
        season = Season.WINTER,
        isDifficult = true
    ),
    SpeciesEntry(
        9, "Eiche", Gender.FEMININE,
        listOf(
            text("Die Eiche ist ein großer Laub-Baum."),
            text("Ihre Blätter haben runde Ausbuchtungen."),
            text("Die Früchte heißen Eicheln."),
            text("Die Eicheln reifen im September und Oktober."),
            text("Viele Tiere suchen Eicheln als Nahrung."),
            text("Alte Eichen bieten vielen Tieren einen Lebens-Raum."),
            text("Manche Eichen werden über 500 Jahre alt."),
            text("Es gibt verschiedene Eichen-Arten.")
        ),
        listOf(
            "Suche in Parks und an Waldrändern."
        ),
        imageResourceIdSq = R.drawable.eiche_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.eiche_1,
                author = "Dimìtar Nàydenov",
                url = "https://commons.wikimedia.org/wiki/File:%D0%9E%D0%B1%D0%B8%D0%BA%D0%BD%D0%BE%D0%B2%D0%B5%D0%BD_%D0%B4%D1%8A%D0%B1_-_%D1%84%D0%B8%D0%B4%D0%B0%D0%BD%D0%BA%D0%B0.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Utar_Sigmal".toUri(),
                caption = "Stieleiche jung"
            ),
            SpeciesImage(
                resourceId = R.drawable.eiche_pan,
                author = "Nikanos",
                url = "https://commons.wikimedia.org/wiki/File:Quercus_Robur_031.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null,
                caption = "Stieleiche mit Eicheln"
            )
        ),
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        10, "Wanzen", Gender.FEMININE,
        listOf(
            text("Wanzen haben 6 Beine."),
            text("Wanzen sind Insekten."),
            text("Es gibt verschiedene Wanzen-Arten."),
            text("Viele haben einen breiten, flachen Körper."),
            text("Es gibt Wanzen in vielen Farben."),
            text("Manche sind grün."),
            text("Andere braun oder rot-schwarz."),
            text("Viele Wanzen saugen Pflanzen-Saft."),
            text("Manche Wanzen können einen starken Geruch abgeben."),
            text("So schützen sie sich vor Feinden.")
        ),
        listOf(
            "Viele Wanzen suchen im Herbst einen Platz für den Winter.",
            "Sie verstecken sich zum Beispiel unter Laub, in Ritzen oder unter Baum-Rinde.",
            "Schau vorsichtig unter Blätter.",
            "Lass Verstecke danach wieder so liegen, wie du sie gefunden hast.",
            "Die roten Feuerwanzen findet man manchmal in großen Gruppen."
        ),
        imageResourceIdSq = R.drawable.wanze_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.wanze_1,
                author = "André Karwath aka Aka",
                url = "https://commons.wikimedia.org/wiki/File:Palomena_prasina_-_top_(aka).jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Aka".toUri(),
                caption = "Grüne Stinkwanze",
                alignment = BiasAlignment(0.0f, 0.4f)
            ),
            SpeciesImage(
                resourceId = R.drawable.wanze_2,
                author = "Jörg Hempel",
                url = "https://commons.wikimedia.org/wiki/File:Pyrrhocoris_apterus_LC0130.jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:LC-de".toUri(),
                caption = "Feuerwanzen"
            ),
            SpeciesImage(
                resourceId = R.drawable.wanze_3,
                author = "Slimguy",
                url = "https://commons.wikimedia.org/wiki/File:2016_09_28_Oxycarenus_lavaterae.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Slimguy".toUri(),
                caption = "Lindenwanze"
            )
        ),
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        11, "Nackt-Schnecke", Gender.FEMININE,
        listOf(
            text("Es gibt verschiedene Nackt-Schnecken."),
            bas {
                appendLineWithBold("Nackt-Schnecken haben", "kein", "sichtbares Haus.")
            },
            text("Ihr Körper ist weich und länglich."),
            text("Ihr Schleim hilft ihnen, über den Boden zu gleiten."),
            text("Auf ihrem Kopf sind 4 Fühler."),
            text("Mit den oberen Fühlern können sie sehen und fühlen."),
            text("Nach Regen sind Nacktschnecken oft besonders aktiv.")
        ),
        listOf(
            "Suche am besten morgens oder nach Regen.",
            "Auf dem Boden oder auf Blättern können glänzende Schleimspuren zu sehen sein.",
            "Bei Trockenheit verstecken sie sich."
        ),
        imageResourceIdSq = R.drawable.nacktschnecke_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.nacktschnecke_1,
                author = "Syrio",
                url = "https://commons.wikimedia.org/wiki/File:Arion_sp._Culloden_02.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Syrio".toUri(),
                caption = "Rote Wegschnecke oder Schwarze Wegschnecke"
            ),
            SpeciesImage(
                resourceId = R.drawable.nacktschnecke_2,
                author = "Donald Hobern",
                url = "https://commons.wikimedia.org/wiki/File:Arion_distinctus_(26732813176).jpg".toUri(),
                license = "CC BY 2.0",
                authorUrl = "https://www.flickr.com/people/25401497@N02".toUri(),
                caption = "Gemeine Wegschnecke"
            ),
            SpeciesImage(
                resourceId = R.drawable.nacktschnecke_3,
                author = "H. Krisp",
                url = "https://commons.wikimedia.org/wiki/File:Genetzte_Ackerschnecke_Deroceras_reticulatum.jpg".toUri(),
                license = "CC BY 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Holleday".toUri(),
                caption = "Genetzte Ackerschnecke"
            )
        ),
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        12, "Gans", Gender.FEMININE,
        listOf(
            text("Gänse sind große Vögel."),
            text("Es gibt verschiedene Gänse-Arten."),
            text("Sie haben einen langen Hals."),
            text("Sie haben Haut zwischen den Zehen."),
            text("Damit können sie gut schwimmen."),
            text("Viele Gänse leben an Seen, Flüssen und auf Wiesen."),
            text("Viele Gänse ziehen im Herbst in wärmere Länder."),
            text("Manche Gänse kommen aus dem Norden zu uns."),
            text("Sie ruhen sich hier aus und fressen."),
            text("Auf ihrem Flug rufen sie laut.")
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
                resourceId = R.drawable.gans_1,
                author = "H005",
                url = "https://commons.wikimedia.org/wiki/File:Graugans_Anser_Anser.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:H005".toUri(),
                caption = "Graugans"
            ),
            SpeciesImage(
                resourceId = R.drawable.gans_2,
                author = "Pedalito",
                url = "https://commons.wikimedia.org/wiki/File:Deutsche_Legegans_Portr%C3%A4t_(6).jpg".toUri(),
                license = "CC0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Pedalito".toUri(),
                alignment = BiasAlignment(0.0f, -0.4f),
                caption = "Deutsche Legegans"
            ),
            SpeciesImage(
                resourceId = R.drawable.gans_3,
                author = "PantheraLeo1359531",
                url = "https://commons.wikimedia.org/wiki/File:Ansichten_vom_Untreusee_20250316_HOF5276_RAW-Export.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:PantheraLeo1359531".toUri(),
                caption = "Kanadagans"
            )
        ),
        season = Season.AUTUMN,
        audioAsset = AudioAsset(
            "asset:///gans.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        13, "Weiden", Gender.FEMININE,
        listOf(
            text("Weiden sind Bäume oder Sträucher."),
            text("Es gibt verschiedene Weiden-Arten."),
            text("Viele Weiden wachsen an Flüssen, Bächen und Seen."),
            text("Ihre Zweige sind oft lang und biegsam."),
            text("Die Blätter sind meistens schmal und länglich."),
            text("Im Herbst werden die Blätter gelb und fallen ab."),
            text("Einige Schmetterlings-Raupen fressen die Blätter."),
            text("Andere Tiere nutzen die Zweige als Versteck."),
            text("Viele kleine Blüten hängen am Zweig dicht zusammen."),
            text("Sie sehen aus wie kleine längliche Büschel."),
            text("Diese Büschel heißen Kätzchen.")
        ),
        listOf(
            "Suche an Ufern, in Parks und auf feuchten Wiesen."
        ),
        imageResourceIdSq = R.drawable.weide_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.weide_1,
                author = "Crusier",
                url = "https://commons.wikimedia.org/wiki/File:Salix_alba_Marki_2.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Crusier".toUri(),
                caption = "Silberweide"
            ),
            SpeciesImage(
                resourceId = R.drawable.weide_2,
                author = "Willow",
                url = "https://commons.wikimedia.org/wiki/File:Salix_caprea_036.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Sal-Weide"
            ),
            SpeciesImage(
                resourceId = R.drawable.weide_3,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Salix_alba_(7).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Silberweide Blatt"
            ),
            SpeciesImage(
                resourceId = R.drawable.weide_4,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Salix_alba_(6).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                alignment = BiasAlignment(0.0f, -0.3f),
                caption = "Silberweide Kätzchen"
            )
        ),
        season = Season.AUTUMN
    ),
    SpeciesEntry(
        19, "Igel", Gender.MASCULINE,
        listOf(
            text("Der Igel hat viele harte Stacheln."),
            text("Die Stacheln sind auf seinem Rücken und auf seinem Kopf."),
            text("Die Stacheln sind besondere Haare."),
            text("Bei Gefahr rollt der Igel sich zu einer Kugel zusammen."),
            text("Im Herbst sucht der Igel einen sicheren Platz für den Winter."),
            text("Von Oktober bis März macht er meistens Winterschlaf."),
            text("Igel schlafen in Laub-Haufen."),
            bas {
                appendLineWithBold("Ein Laub-Haufen ist aber", "kein", "Beweis dafür, dass dort ein Igel lebt.")
            },
            text("Lass Laub-Haufen liegen und störe sie nicht.")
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
                resourceId = R.drawable.igel_1,
                author = "Jörg Hempel",
                url = "https://commons.wikimedia.org/wiki/File:Erinaceus_europaeus_LC0119.jpg".toUri(),
                license = "CC BY-SA 2.0 DE",
                authorUrl = "https://commons.wikimedia.org/wiki/User:LC-de".toUri(),
                caption = "Igel"
            ),
            SpeciesImage(
                resourceId = R.drawable.igel_2,
                author = "James Lindsey",
                url = "https://commons.wikimedia.org/wiki/File:Erinaceus.europaeus.tracks.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null,
                caption = "Fuß-Spuren"
            )
        ),
        season = Season.AUTUMN,
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///igel.mp3".toUri(),
            "Schnaufen und Boxen",
            "CC BY-SA 3.0",
            "Tembrock",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        18, "Rotfuchs", Gender.MASCULINE,
        listOf(
            text("Der Rotfuchs hat meistens rotbraunes Fell."),
            text("Sein Bauch ist heller."),
            text("Sein Schwanz ist lang und buschig."),
            text("Die Spitze ist oft weiß."),
            text("Füchse leben auch in Städten."),
            text("Sie finden Nahrung und Verstecke in Gärten, Parks und auf Friedhöfen."),
            text("Sie fressen zum Beispiel kleine Tiere und Regenwürmer."),
            text("Ein Rotfuchs kann ungefähr 40 verschiedene Laute machen."),
            text("Manche Laute klingen wie ein heiserer Schrei."),
            text("Andere klingen wie Hunde-Bellen.")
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
                url = "https://commons.wikimedia.org/wiki/File:Vulpes_vulpes_1_(Martin_Mecnarowski).jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Trachemys~commonswiki/Martin_Mecnarowski".toUri(),
                caption = "Rotfuchs"
            ),
            SpeciesImage(
                resourceId = R.drawable.fuchs_2,
                author = "Malene Thyssen",
                url = "https://commons.wikimedia.org/wiki/File:R%C3%B8d_r%C3%A6v_(Vulpes_vulpes).jpg".toUri(),
                license = "CC BY 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Malene".toUri(),
                caption = "Rotfuchs"
            ),
            SpeciesImage(
                resourceId = R.drawable.fuchs_3,
                author = "Erfil",
                url = "https://commons.wikimedia.org/wiki/File:Caminozorro.JPG?uselang=de".toUri(),
                license = "CC BY 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Erfil".toUri(),
                caption = "Spuren im Schnee"
            )
        ),
        season = Season.AUTUMN,
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///fuchs.mp3".toUri(),
            "Fuchsruf",
            "CC BY-SA 3.0",
            "Gnensch",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        17, "Eichhörnchen", Gender.NEUTRUM,
        listOf(
            text("Das Eichhörnchen hat einen langen, buschigen Schwanz."),
            text("Sein Fell kann rot, braun oder fast schwarz sein."),
            text("Sein Bauch ist weiß oder cremefarben."),
            text("Im Herbst sammelt es Nüsse und Samen."),
            text("Es versteckt einen Teil seiner Nahrung im Boden."),
            text("So hat es im Winter etwas zu fressen."),
            text("Manche versteckten Samen wachsen später zu neuen Pflanzen."),
            text("Die Zähne von Eichhörnchen wachsen ihr ganzes Leben lang."),
            text("Deshalb müssen sie regelmäßig harte Nahrung nagen."),
            text("Ihr Nest heißt Kobel.")
        ),
        listOf(
            "Suche in Parks mit vielen Bäumen.",
            "Schau auf die Stämme und in die Äste.",
            "Bleib eine Weile ruhig stehen.",
            "Du kannst auch angeknabberte Nüsse finden.",
            "Du kannst kleine Pfoten-Abdrücke im feuchten Boden sehen.",
            "Hoch oben in Bäumen gibt es manchmal ein rundes Nest."
        ),
        imageResourceIdSq = R.drawable.eichhoernchen_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.eichhoernchen_pan,
                author = "Petra Taenzer",
                url = "https://commons.wikimedia.org/wiki/File:Eichh%C3%B6rnchen_(132716067).jpeg".toUri(),
                license = "CC BY 3.0",
                authorUrl = "https://500px.com/PetraTaenzer".toUri(),
                caption = "Eichhörnchen mit Nuss"
            ),
            SpeciesImage(
                resourceId = R.drawable.eichhoernchen_2,
                author = "Darkone",
                url = "https://commons.wikimedia.org/wiki/File:Red_squirrel_(Sciurus_vulgaris).jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Darkone".toUri(),
                caption = "Eichhörnchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.eichhoernchen_3,
                author = "Crusier",
                url = "https://commons.wikimedia.org/wiki/File:Sciurus_vulgaris_Park_Skaryszewski_3.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Crusier".toUri(),
                alignment = BiasAlignment(0f, 0.6f),
                caption = "Am Baum"
            )
        ),
        season = Season.AUTUMN,
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///eichhoernchen.mp3".toUri(),
            "Keckern",
            "CC BY-SA 3.0",
            "Gnensch",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        16, "Rotkehlchen", Gender.NEUTRUM,
        listOf(
            text("Das Rotkehlchen ist ein kleiner Vogel."),
            text("Seine Brust und seine Kehle sind orange-rot."),
            text("Sein Rücken ist braun."),
            text("Sein Bauch ist hell."),
            text("Es frisst kleine Tiere."),
            text("Dazu gehören Insekten, Spinnen, Würmer und Schnecken."),
            text("Einige Rotkehlchen ziehen im Herbst in wärmere Gebiete."),
            text("Andere bleiben hier."),
            text("Sein Gesang ist fast das ganze Jahr zu hören."),
            text("Manchmal singt es sogar nachts."),
            text("Das passiert besonders oft in der Nähe von Straßen-Laternen.")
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
                resourceId = R.drawable.rotkehlchen_1,
                author = "Joefrei",
                url = "https://commons.wikimedia.org/wiki/File:Rotkehlchenportrait_aus_ca._1_Meter_Entfernung.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Rotkehlchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.rotkehlchen_2,
                author = "Charlesjsharp",
                url = "https://commons.wikimedia.org/wiki/File:European_robin_(Erithacus_rubecula)_juvenile.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Jungtier"
            ),
            SpeciesImage(
                resourceId = R.drawable.rotkehlchen_pan,
                author = "Diego Delso",
                url = "https://commons.wikimedia.org/wiki/File:Petirrojo_europeo_(Erithacus_rubecula),_Tierpark_Hellabrunn,_M%C3%BAnich,_Alemania,_2012-06-17,_DD_01.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Rotkehlchen"
            )
        ),
        season = Season.AUTUMN,
        isDifficult = true,
        audioAsset = AudioAsset(
            "asset:///rotkehlchen.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://suche.tierstimmenarchiv.de".toUri(),
            null
        )
    ),
    SpeciesEntry(
        15, "Rosskastanie", Gender.FEMININE,
        listOf(
            text("Die Rosskastanie ist ein großer Baum."),
            text("Ihre Blätter sind groß."),
            text("Ein Blatt besteht aus mehreren kleineren Teilen."),
            text("Im Herbst fallen braune Kastanien auf den Boden."),
            text("Sie stecken zuerst in einer grünen Hülle mit Stacheln."),
            text("Die Früchte reifen im September und Oktober."),
            text("Man kann die Kastanien nicht essen.")
        ),
        listOf(
            "Suche in Parks und auf Spiel-Plätzen.",
            "Ohne Früchte kann es schwieriger sein, den Baum zu erkennen."
        ),
        imageResourceIdSq = R.drawable.kastanie_pan,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.kastanie_pan,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Aesculus_hippocastanum_(14).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Blatt"
            ),
            SpeciesImage(
                resourceId = R.drawable.kastanie_2,
                author = "Alina Zienowicz Ala z",
                url = "https://commons.wikimedia.org/wiki/File:Kasztan_oo003.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://pl.wikipedia.org/wiki/User:Ala_z".toUri(),
                caption = "Blüten"
            ),
            SpeciesImage(
                resourceId = R.drawable.kastanie_3,
                author = "Solipsist",
                url = "https://commons.wikimedia.org/wiki/File:Aesculus_hippocastanum_fruit_(jha).jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://en.wikipedia.org/wiki/User:Solipsist".toUri(),
                caption = "Frucht"
            ),
            SpeciesImage(
                resourceId = R.drawable.kastanie_4,
                author = "Nikanos",
                url = "https://commons.wikimedia.org/wiki/File:Aesculus_hippocastanum_20.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = null,
                caption = "Baum",
                alignment = BiasAlignment(0.0f, -0.1f)
            )
        ),
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        14, "Walnuss", Gender.FEMININE,
        listOf(
            text("Der Walnuss-Baum ist groß."),
            text("Seine Blätter bestehen aus mehreren kleinen Blättern."),
            text("Wenn du ein Blatt vorsichtig zwischen den Fingern reibst, riecht es kräftig."),
            text("Die Walnüsse reifen im September und Oktober."),
            text("Ihre äußere Hülle ist zuerst grün."),
            text("Später wird sie braun und platzt auf."),
            text("Dann fällt die Walnuss heraus."),
            text("Ein Walnuss-Baum kann bis zu 200 Jahre alt werden.")
        ),
        listOf(
            "Suche in Gärten und Parks.",
            "Walnussbäume findet man nur an wenigen Orten."
        ),
        imageResourceIdSq = R.drawable.walnuss_3,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.walnuss_3,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Juglans_regia_(10).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Blatt"
            ),
            SpeciesImage(
                resourceId = R.drawable.walnuss_1,
                author = "Kruczy89",
                url = "https://commons.wikimedia.org/wiki/File:Juglans_regia_-_male_inflorescences.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Kruczy89".toUri(),
                caption = "männliche Blütenstände"
            ),
            SpeciesImage(
                resourceId = R.drawable.walnuss_2,
                author = "Böhringer Friedrich",
                url = "https://commons.wikimedia.org/wiki/File:Juglans_regia_Echte_Walnussfrucht_1.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "https://commons.wikimedia.org/wiki/User:B%C3%B6hringer".toUri(),
                caption = "Frucht"
            ),
        ),
        season = Season.AUTUMN,
        isDifficult = true
    ),
    SpeciesEntry(
        1, "Hummel", Gender.FEMININE,
        listOf(
            text("Hummeln sind rund und dicht behaart."),
            text("Sie besuchen viele Blüten."),
            text("Dabei helfen sie vielen Pflanzen."),
            text("Sie fliegen auch an kühlen Tagen."),
            text("Es gibt viele verschiedene Hummeln."),
            text("Hummeln sind Insekten."),
            text("Insekten haben 6 Beine.")
        ),
        listOf(
            "Suche auf Blumen im Garten oder am Wegrand.",
            "Warte ruhig an einer Blüte."
        ),
        imageResourceIdSq = R.drawable.hummel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.hummel_1,
                author = "M. Betley",
                url = "https://commons.wikimedia.org/wiki/File:Bombus_terrestris1_trzmiel_ziemny_small.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Dunkle Erd-Hummel"
            ),
            SpeciesImage(
                resourceId = R.drawable.hummel_2,
                author = "Ivar Leidus",
                url = "https://commons.wikimedia.org/wiki/File:Bombus_lapidarius_(male)_-_Centaurea_scabiosa_-_Keila.jpg".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Iifar".toUri(),
                caption = "Steinhummel"
            )
        ),
        season = Season.SUMMER,
        audioAsset = AudioAsset(
            "asset:///hummel.mp3".toUri(),
            "Flug-Geräusche",
            "CC BY-SA 3.0",
            "Günter Tembrock",
            "https://suche.tierstimmenarchiv.de/search/showdetails.html?unique_identifier=TSA:0594_Hummel_Fluggeraeusche".toUri(),
            null
        )
    ),
    SpeciesEntry(
        2, "Libellen", Gender.FEMININE,
        listOf(
            text("Libellen haben 4 durchsichtige Flügel."),
            text("Sie haben einen langen Körper."),
            text("Sie haben große Augen."),
            text("Sie fliegen sehr schnell."),
            text("Die Jungen leben im Wasser."),
            text("Es gibt viele verschiedene Libellen."),
            text("Libellen sind Insekten."),
            text("Insekten haben 6 Beine.")
        ),
        listOf(
            "Suche am Teich oder am Bach.",
            "Warte am Ufer.",
            "Libellen kommen oft zurück."
        ),
        imageResourceIdSq = R.drawable.libelle_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.libelle_1,
                author = "FK1954",
                url = "https://commons.wikimedia.org/wiki/File:Calopteryx_splendens,_male.jpg".toUri(),
                license = "CC0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:FK1954".toUri(),
                alignment = Alignment.BottomCenter,
                caption = "Gebänderte Prachtlibelle Männchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.libelle_2,
                author = "Andreas Eichler",
                url = "https://commons.wikimedia.org/wiki/File:2013.08.04.-15-Ladenburg-Gebaenderte_Prachtlibelle-Weibchen.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Hockei".toUri(),
                caption = "Gebänderte Prachtlibelle Weibchen"
            ),
            SpeciesImage(
                resourceId = R.drawable.libelle_3,
                author = "Loz",
                url = "https://commons.wikimedia.org/wiki/File:Coenagrion_puella_3(loz).jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Loz".toUri(),
                caption = "Hufeisen-Azurjungfer"
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        3, "Schmetterling", Gender.MASCULINE,
        listOf(
            text("Schmetterlinge haben 4 bunte Flügel."),
            text("Sie trinken Nektar aus Blüten."),
            text("Sie leben zuerst als Raupen."),
            text("Später wird aus der Raupe der Schmetterling."),
            text("Es gibt viele verschiedene Schmetterlinge."),
            text("Schmetterlinge sind Insekten."),
            text("Insekten haben 6 Beine.")
        ),
        listOf(
            "Suche Schmetterlinge auf einer Wiese oder im Garten.",
            "Sie fliegen bei Sonne."
        ),
        imageResourceIdSq = R.drawable.schmetterling_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.schmetterling_1,
                author = "Jörg Hempel",
                url = "https://commons.wikimedia.org/wiki/File:Aglais_urticae_LC0310.jpg".toUri(),
                license = "CC BY-SA 3.0 DE",
                authorUrl = "https://commons.wikimedia.org/wiki/User:LC-de".toUri(),
                caption = "Kleiner Fuchs"
            ),
            SpeciesImage(
                resourceId = R.drawable.schmetterling_2,
                author = "Xulescu g",
                url = "https://commons.wikimedia.org/wiki/File:Apatura_iris_female.jpg".toUri(),
                license = "CC BY-SA 2.0",
                authorUrl = "https://www.flickr.com/people/59161444@N05".toUri(),
                caption = "Großer Schillerfalter"
            ),
            SpeciesImage(
                resourceId = R.drawable.schmetterling_3,
                author = "Böhringer Friedrich",
                url = "https://commons.wikimedia.org/wiki/File:Colias_hyale,_Goldene_Acht_04.JPG".toUri(),
                license = "CC BY-SA 3.0 AT",
                authorUrl = "mailto:rufre@lenz-nenning.at".toUri(),
                caption = "Goldene Acht"
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        4, "Brennnessel", Gender.FEMININE,
        listOf(
            text("Brennnesseln sind grüne Pflanzen mit Blättern."),
            text("Sie haben gezackte Blätter."),
            text("Sie können auf der Haut brennen."),
            bas {
                appendLineWithBold("Es ist", "nicht", "gefährlich.")
            },
            bas {
                appendLineWithBold("Fasse sie trotzdem besser", "nicht", "an.")
            },
            text("Viele Raupen fressen Brennnesseln."),
            text("Darum sind sie wichtig für viele Tiere."),
            text("Menschen nutzen die Blätter für Tee.")
        ),
        listOf(
            "Suche Brennnesseln am Wegrand oder am Zaun."
        ),
        imageResourceIdSq = R.drawable.brennnessel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.brennnessel_2,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Urtica_dioica_(16).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Große Brennnessel"
            ),
            SpeciesImage(
                resourceId = R.drawable.brennnessel_1,
                author = "Jerome Prohaska",
                url = "https://commons.wikimedia.org/wiki/File:Urtica_dioica_stinging_hair.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Brenn-Haar von Große Brennnessel"
            ),
            SpeciesImage(
                resourceId = R.drawable.brennnessel_3,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Urtica_dioica_(2).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Blatt Große Brennnessel"
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        5, "Klee", Gender.MASCULINE,
        listOf(
            text("Klee hat meist 3 Blätter."),
            text("Die Blüten sind weiß oder rosa."),
            text("Es gibt meistens sehr viel Klee an einem Ort."),
            text("Er gibt Nahrung für viele Hummeln."),
            text("Viele Tiere fressen Klee."),
            text("Klee mit 4 Blättern soll Glück bringen.")
        ),
        listOf(
            "Suche Klee auf einer Wiese, im Rasen oder am Wegrand."
        ),
        imageResourceIdSq = R.drawable.klee_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.klee_1,
                author = "Algirdas",
                url = "https://commons.wikimedia.org/wiki/File:Trifolium_repens1.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://lt.wikipedia.org/wiki/User:Algirdas".toUri(),
                caption = "Weißklee"
            ),
            SpeciesImage(
                resourceId = R.drawable.klee_2,
                author = "Sanja565658",
                url = "https://commons.wikimedia.org/wiki/File:Trifolium_medium_01.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Sanja565658".toUri(),
                caption = "Wiesenklee"
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        6, "Disteln", Gender.FEMININE,
        listOf(
            text("Disteln haben einen runden Blüten-Kopf."),
            text("Er ist lila oder rosa."),
            text("Die Blätter haben spitze Stacheln."),
            text("Sie geben Nahrung für viele Hummeln und Schmetterlinge."),
            text("Vögel fressen die Samen.")
        ),
        listOf(
            "Suche Disteln auf einer sonnigen Wiese."
        ),
        imageResourceIdSq = R.drawable.distel_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.distel_1,
                author = "Robert Flogaus-Faust",
                url = "https://commons.wikimedia.org/wiki/File:Carduus_crispus_RF.jpg".toUri(),
                license = "CC BY 4.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Robert_Flogaus-Faust".toUri(),
                caption = "Krause Distel",
                alignment = Alignment.TopCenter
            ),
            SpeciesImage(
                resourceId = R.drawable.distel_2,
                alignment = Alignment.TopCenter,
                author = "Ivar Leidus",
                url = "https://commons.wikimedia.org/wiki/File:Cirsium_arvense_-_p%C3%B5ldohakas.jpg".toUri(),
                license = "CC BY 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Iifar".toUri(),
                caption = "Ackerkratz-Distel"
            ),
            SpeciesImage(
                resourceId = R.drawable.distel_3,
                author = "AnRo0002",
                url = "https://commons.wikimedia.org/wiki/File:29121022Wegdistel_Hockenheimer_Rheinbogen3.jpg".toUri(),
                license = "CC BY 1.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:AnRo0002".toUri(),
                caption = "Weg-Distel"
            )


        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        7, "Ahorn", Gender.MASCULINE,
        listOf(
            text("Seine Blätter sehen fast wie eine Hand aus."),
            text("Sie haben 5 Spitzen."),
            text("Die Früchte haben 2 Flügel."),
            text("Sie drehen sich beim Fallen durch die Luft."),
            text("Im Herbst sind die Blätter gelb oder rot."),
            text("Die Blüten geben im Frühling vielen Insekten Nahrung."),
            text("Ahorn ist ein Laub-Baum."),
            text("Es gibt verschiedene Ahorn-Bäume.")
        ),
        listOf(
            "Suche Ahorn im Park oder am Straßenrand."
        ),
        imageResourceIdSq = R.drawable.ahorn_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.ahorn_1,
                author = "Alice Kracht",
                url = "https://offene-naturfuehrer.de/web/Datei:Acer_pseudoplatanus_(32).JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Berg-Ahorn Frucht"
            ),
            SpeciesImage(
                resourceId = R.drawable.ahorn_2,
                author = "Alice Kracht",
                url = "http://species-id.net/openmedia/File:Acer_platanoides_%286%29.JPG".toUri(),
                license = "CC BY-SA 4.0",
                authorUrl = null,
                caption = "Spitz-Ahorn Blatt"
            )
        ),
        season = Season.SUMMER
    ),
    SpeciesEntry(
        8, "Meisen", Gender.FEMININE,
        listOf(
            text("Meisen hängen oft mit dem Kopf nach unten an Ästen."),
            text("Sie hüpfen schnell durch Bäume und Sträucher."),
            text("Sie haben einen kurzen Schnabel."),
            text("Im Frühling füttern sie ihre Jungen mit Raupen."),
            text("Meisen sind Vögel.")
        ),
        listOf(
            "Schau in Bäume und Sträucher.",
            "Höre auf ihren Gesang."
        ),
        imageResourceIdSq = R.drawable.meise_sq,
        images = listOf(
            SpeciesImage(
                resourceId = R.drawable.meise_1,
                author = "Andreas Trepte",
                url = "https://commons.wikimedia.org/wiki/File:Great-Tit.jpg".toUri(),
                license = "CC BY-SA 2.5",
                authorUrl = "http://photo-natur.de".toUri(),
                caption = "Kohl-Meise"
            ),
            SpeciesImage(
                resourceId = R.drawable.meise_2,
                author = "Maximilian Dorsch",
                url = "https://commons.wikimedia.org/wiki/File:ParusCaeruleus.jpg".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = null,
                caption = "Blau-Meise"
            ),
            SpeciesImage(
                resourceId = R.drawable.meise_3,
                author = "Aviceda",
                url = "https://commons.wikimedia.org/wiki/File:Coal_tit_UK09.JPG".toUri(),
                license = "CC BY-SA 3.0",
                authorUrl = "https://commons.wikimedia.org/wiki/User:Aviceda".toUri(),
                caption = "Tannen-Meise"
            )
        ),
        season = Season.SUMMER,
        audioAsset = AudioAsset(
            "asset:///meise.mp3".toUri(),
            "Gesang",
            "CC BY-SA 3.0",
            "Frommolt",
            "https://naturblick.museumfuernaturkunde.berlin/species/portrait/29132".toUri(),
            null
        )
    ),
    SpeciesEntry(
        21, "Teichfrosch", Gender.MASCULINE,
        listOf(
            text("Er ist meistens grün und hat dunkle Flecken auf dem Rücken."),
            text("Er hat lange Hinterbeine."),
            text("Damit kann er weit springen."),
            text("Seine Füße helfen ihm beim Schwimmen."),
            text("Bei Gefahr springt er schnell ins Wasser."),
            text("Teichfrösche fressen Insekten und andere kleine Tiere."),
            text("Die Männchen quaken und rufen im Sommer die Weibchen.")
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
                authorUrl = "https://commons.wikimedia.org/wiki/User:Grand-Duc".toUri(),
                caption = "Teichfrosch"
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
            text("Das Tagpfauenauge ist ein auffälliger Schmetterling."),
            text("Seine Flügel sind orange, braun und schwarz."),
            text("Auf jedem Flügel hat es einen großen Fleck."),
            text("Der Fleck sieht wie ein Auge aus."),
            text("Bei Gefahr öffnet es schnell seine Flügel."),
            text("Die großen Augen-Flecken können Feinde erschrecken."),
            text("Seine Raupen fressen Brennnesselblätter."),
            text("Es überwintert an geschützten Orten.")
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
