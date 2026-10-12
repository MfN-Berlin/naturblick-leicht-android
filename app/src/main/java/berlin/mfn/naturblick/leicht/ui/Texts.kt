/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize


@Composable
fun Headline(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.headlineMedium
) {
    Text(
        text = text,
        style = style,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )
}

@Composable
fun HeadlineSmall(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.headlineSmall
) {
    Text(
        text = text,
        style = style,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )
}

@Composable
fun BodyText(text: String, fontWeight: FontWeight = FontWeight.Normal) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = fontWeight
    )
}

@Composable
fun BodyText(
    text: AnnotatedString
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.3,
    )
}

@Composable
fun ButtonText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontSize = buttonTextSize,
        lineHeight = buttonTextSize,
        style = MaterialTheme.typography.bodyMedium.copy(
            lineBreak = LineBreak.Heading
        ),
        modifier = modifier
    )
}