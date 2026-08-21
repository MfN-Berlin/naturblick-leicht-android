/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding

@Composable
fun Div(headline: String, body: AnnotatedString) {
    Column(verticalArrangement = Arrangement.spacedBy(halfPadding)) {
        Headline(headline)
        BodyText(body)
    }
}

@Composable
fun Div(headline: String, body: String) {
    Div(headline, AnnotatedString(body))
}