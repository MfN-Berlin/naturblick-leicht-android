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
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.startNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

private val privacy = "Datenschutz"
val privacyText = buildAnnotatedString {
    appendLine("1. Einleitung\n")
    appendLine("Bei der Nutzung der App werden ausschließlich Daten, die für die Funktion der App notwendig sind, erhoben. Sämtliche Daten werden lokal auf dem Gerät gespeichert.\n")
    appendLine("2. Kontaktdaten des Datenschutzbeauftragten\n")
    append("Datenschutzbeauftragter des Museums für Naturkunde:\nTel.: +49 30 889140 - 8440\nE-Mail: ")
    withLink(LinkAnnotation.Url("mailto:datenschutz@mfn.berlin")) {
        append("datenschutz@mfn.berlin")
    }
}

@Composable
fun PrivacyScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = edgePadding, vertical = defaultPadding),
        verticalArrangement = Arrangement.spacedBy(defaultPadding)
    ) {
        DefaultHeaderLayout(
            iconId = R.drawable.outline_info_24,
            ttsModel = ttsModel,
            title = privacy,
            tts = buildString {
                appendLine(privacy)
                appendLine(privacyText)
            }
        )
        Headline(privacy)
        BodyText(privacyText)
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}