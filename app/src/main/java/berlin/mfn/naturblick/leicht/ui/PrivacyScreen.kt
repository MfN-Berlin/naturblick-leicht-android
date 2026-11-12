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
    textBlock(subtitle = "2. Wer ist für den Datenschutz verantwortlich") {
        line("Museum für Naturkunde Berlin")
        line("Invalidenstr. 43")
        line("10115 Berlin")
        paragraph()
        line("Datenschutzbeauftragter des Museums für Naturkunde:")
        line("Tel.: +49 30 889140 - 8440")
        line {
            append("E-Mail: ")
            withLink(LinkAnnotation.Url("mailto:datenschutz@mfn.berlin")) {
                append("datenschutz@mfn.berlin")
            }
        }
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
