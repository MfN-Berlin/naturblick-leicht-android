/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig

@Composable
fun Div(headline: String, body: AnnotatedString, layoutConfig: LayoutConfig) {
    Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)) {
        Headline(headline)
        EasyText(body)
    }
}

@Composable
fun Div(headline: String, body: List<AnnotatedString>, layoutConfig: LayoutConfig) {
    Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)) {
        Headline(headline)
        body.forEach { s ->
            EasyText(s)
        }
    }
}