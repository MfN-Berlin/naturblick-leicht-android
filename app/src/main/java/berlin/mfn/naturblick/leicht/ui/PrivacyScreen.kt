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
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.startNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.util.appendLineWithBold
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

private val privacy = "Datenschutz-Erklärung"



val privacyText = buildAnnotatedString {
    appendLine("1. Einleitung\n")
    appendLine("Die App speichert nur wenige Daten.")
    appendLine("Die Daten werden nur auf deinem Gerät gespeichert.")
    appendLine("\nDie App speichert:\n")
    appendLine("Welche Entdeckungen du gemacht hast.")
    appendLine("Wann du die Entdeckungen gemacht haben.")
    appendLineWithBold("\nDie App speichert", "keine", "persönlichen Daten von dir.\n");

    appendLineWithBold("Die Daten werden", "nicht", "an uns geschickt.")
    appendLineWithBold("Die Daten werden", "nicht", "an andere Personen oder Firmen weitergegeben.")
    appendLineWithBold("Die App benutzt","kein", "Tracking.");

    appendLine("\nLösche die App und es werden auch alle gespeicherten Daten gelöscht.");

    appendLine("\n2. Wer ist für den Datenschutz verantwortlich\n")
    appendLine("Museum für Naturkunde Berlin")
    appendLine("Invalidenstr. 43")
    appendLine("10115 Berlin\n")

    append("Datenschutzbeauftragter des Museums für Naturkunde:\nTel.: +49 30 889140 - 8440\nE-Mail: ")
    withLink(LinkAnnotation.Url("mailto:datenschutz@mfn.berlin")) {
        append("datenschutz@mfn.berlin")
    }
}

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
            iconId = R.drawable.outline_info_24,
            ttsModel = ttsModel,
            title = startNavTitle,
            tts = buildString {
                appendLine(privacy)
                appendLine(privacyText)
            }
        )
        Div(privacy, privacyText, layoutConfig)
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}