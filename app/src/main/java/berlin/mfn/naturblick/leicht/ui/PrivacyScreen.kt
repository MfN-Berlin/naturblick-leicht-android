/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val privacyTitle = "Daten-Schutz"

val privacyBlocks = listOf(
    textBlock(subtitle = "1. Einleitung") {
        line("Die App speichert nur wenige Daten.")
        line("Die Daten werden nur auf deinem Gerät gespeichert.")
        paragraph()
        line("Die App speichert:")
        paragraph()
        line("Welche Entdeckungen du gemacht hast.")
        line("Wann du die Entdeckungen gemacht hast.")
        paragraph()
        lineWithBold("Die App speichert", "keine", "persönlichen Daten von dir.")
        paragraph()
        lineWithBold("Die Daten werden", "nicht", "an uns geschickt.")
        lineWithBold("Die Daten werden", "nicht", "an andere Personen oder Firmen weitergegeben.")
        lineWithBold("Die App benutzt", "kein", "Tracking.")
        paragraph()
        line("Lösche die App und es werden auch alle gespeicherten Daten gelöscht.")
    },

    textBlock(subtitle = "2. Rückmeldung per E-Mail") {
        line("Du kannst uns eine E-Mail schreiben.")
        line("Dann bekommen wir:")
        line("• deine E -Mail - Adresse,")
        line("• deinen Namen, wenn du ihn angibst,")
        line("• deine Nachricht.")
        line("Wir nutzen diese Daten, um dir zu antworten und die App zu verbessern.")
        lineWithBold("Wir löschen die Daten, wenn wir sie", "nicht", "mehr benötigen.")
    },

    textBlock(subtitle = "3. Umfrage") {
        line("Fach-Kräfte und Begleit-Personen können an einer freiwilligen Umfrage teilnehmen.")
        lineWithBold("Die Umfrage wird mit", "lamaPoll", "durchgeführt.")
        line("Beim Öffnen verlässt du die App.")
        line("Wir nutzen die Antworten für unsere Forschung und um die App zu verbessern. ")
        line("Name und E-Mail-Adresse können freiwillig angegeben werden.")
        lineWithBold("Dann ist die Rückmeldung", "nicht", "anonym.")
        line("Weitere Informationen zum Daten-Schutz stehen direkt bei der Umfrage .")
    },

    textBlock(subtitle = "4. Wer ist für den Daten-Schutz verantwortlich") {
        line("Museum für Naturkunde Berlin")
        line("Invalidenstr. 43")
        line("10115 Berlin")
        paragraph()
        line("Vertreten durch:")
        line("Prof. Dr. Johannes Vogel")
        line("General-Direktor des Museums für Naturkunde Berlin")
        line {
            append("E-Mail: ")
            withLink(LinkAnnotation.Url("mailto:johannes.vogel@mfn.berlin")) {
                append("johannes.vogel@mfn.berlin")
            }
        }
        line("Telefon: +49 30 889140-8544")
        paragraph()
        line("Datenschutzbeauftragter des Museums für Naturkunde:")
        line {
            append("E-Mail: ")
            withLink(LinkAnnotation.Url("mailto:datenschutz@mfn.berlin")) {
                append("datenschutz@mfn.berlin")
            }
        }
        line("Telefon: +49 30 889140-8440")
    },

    textBlock(subtitle = "5. Welche Rechte hast du?") {
        line("Du kannst deine Einwilligung jederzeit zurücknehmen.")
        line("Du kannst uns fragen, welche Daten wir von dir gespeichert haben.")
        line("Du kannst verlangen:")
        paragraph()
        line("• Wir sollen falsche Daten verbessern.")
        line("• Wir sollen deine Daten löschen.")
        line("• Wir sollen deine Daten nur noch eingeschränkt nutzen.")
        line("• Wir sollen dir deine Daten übergeben.")
        paragraph()
        line("Du kannst dich bei der Berliner Beauftragten für Daten-Schutz beschweren.")
    }
)

@Composable
fun PrivacyScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
    val layoutConfig = LocalLayoutConfig.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
    ) {
        DefaultHeaderLayout(
            iconId = null,
            ttsModel = ttsModel,
            title = privacyTitle,
            tts = buildString {
                appendLine(privacyTitle)
                append(privacyBlocks.ttsText)
            }
        )
        TextBlocks(privacyBlocks)
        IconButton(
            text = back,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}
