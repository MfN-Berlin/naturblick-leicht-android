/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.withStyle
import berlin.mfn.naturblick.leicht.ui.theme.buttonLineHeight
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize
import berlin.mfn.naturblick.leicht.ui.theme.lineHeight

const val back = "Zurück"
fun bas(builder: AnnotatedString.Builder.() -> Unit): AnnotatedString =
    buildAnnotatedString(builder)

fun AnnotatedString.Builder.boldAppend(text: String) {
    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
        append(text)
    }
}

// Kurzform für Text ohne Formatierung
fun text(text: String): AnnotatedString = AnnotatedString(text)

// Text, in dem **so** markierte Stellen fett dargestellt werden
fun md(text: String): AnnotatedString = buildAnnotatedString {
    text.split("**").forEachIndexed { index, part ->
        if (index % 2 == 1) boldAppend(part) else append(part)
    }
}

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
fun EasyText(text: String, modifier: Modifier = Modifier) {
    EasyText(buildAnnotatedString { append(text) }, modifier = modifier)
}

@Composable
fun EasyText(
    text: AnnotatedString,
    inlineContent: Map<String, InlineTextContent>? = null,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.bodyLarge,
        lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * lineHeight,
        inlineContent = inlineContent ?: mapOf()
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
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
fun ButtonText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontSize = buttonTextSize,
        lineHeight = buttonLineHeight,
        style = MaterialTheme.typography.bodyMedium.copy(
            lineBreak = LineBreak.Heading
        ),
        modifier = modifier
    )
}