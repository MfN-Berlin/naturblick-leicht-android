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
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.startNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

private val accessibility = "Barrierefreiheit"
private val accessibilityText = buildAnnotatedString {
    appendLine("Stand: August 2026; Version 1.0.0")
    appendLine("Die App soll möglichst vielen Menschen zugänglich sein – unabhängig von körperlichen oder kognitiven Einschränkungen. Wir sind bemüht, die App barrierefrei zugänglich zu machen. Rechtsgrundlage sind das Behindertengleichstellungsgesetz (BGG) und die Barrierefreie-Informationstechnik-Verordnung (BITV 2.0).\n")
    appendLine("Wenn Sie Barrieren feststellen oder Hinweise geben möchten, freuen wir uns über Ihre Nachricht.\n")
}

@Composable
fun AccessibilityScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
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
            title = accessibility,
            tts = buildString {
                appendLine(accessibility)
                appendLine(accessibilityText)
            }
        )
        Headline(accessibility)
        BodyText(accessibilityText)
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}