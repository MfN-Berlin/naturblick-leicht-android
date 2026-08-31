/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.util

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import java.util.Locale

fun String.capitalized(): String =
    replaceFirstChar {
        if (it.isLowerCase()) it.titlecase(Locale.GERMAN)
        else it.toString()
    }

fun AnnotatedString.Builder.appendLineWithBold(prefix: String, bold: String, postfix: String) {
    append(prefix)
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        append(" $bold ")
    }
    appendLine(postfix)
}