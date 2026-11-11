/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.data.Copyright
import berlin.mfn.naturblick.leicht.ui.theme.sleep50
import berlin.mfn.naturblick.leicht.ui.theme.sleep500

val OnWhiteLinkStyle: TextLinkStyles
    get() = TextLinkStyles(
        style = SpanStyle(
            color = sleep500,
            textDecoration = TextDecoration.Underline
        ),
    )
val OnBlueLinkStyle: TextLinkStyles
    get() = TextLinkStyles(
        style = SpanStyle(
            color = sleep50,
            textDecoration = TextDecoration.Underline
        ),
    )

private val OFFLINE_SOURCES = listOf("offene-naturfuehrer.de", "species-id.net")

val Copyright.sourceName: String
    get() = url.toUri().host?.removePrefix("www.") ?: url

private fun licenceToLink(licence: String, linkStyles: TextLinkStyles): AnnotatedString {

    fun sa(licence: String): String {
        return if (licence.contains("sa"))
            "-sa"
        else
            ""
    }

    fun version(licence: String): String {
        return if (licence.contains("1.0"))
            "1.0"
        else if (licence.contains("2.0"))
            "2.0"
        else if (licence.contains("2.5"))
            "2.5"
        else if (licence.contains("3.0"))
            "3.0"
        else if (licence.contains("4.0"))
            "4.0"
        else
            ""
    }

    val l = licence.lowercase()
    return if (l.contains("cc0") || l.contains("cc 0"))
        buildAnnotatedString {
            withLink(
                LinkAnnotation.Url(
                    "https://creativecommons.org/publicdomain/zero/1.0",
                    linkStyles
                )
            ) {
                append(licence)
            }
        }
    else if (l.contains("cc") && l.contains("by"))
        buildAnnotatedString {
            withLink(
                LinkAnnotation.Url(
                    "https://creativecommons.org/licenses/by${sa(l)}/${version(l)}",
                    linkStyles
                )
            ) {
                append(licence)
            }
        }
    else
        buildAnnotatedString { append(licence) }
}

@Composable
fun CopyrightText(
    copyright: Copyright,
    isOnCard: Boolean,
    audio: Boolean = false
) {
    val linkStyles = if (isOnCard) OnWhiteLinkStyle else OnBlueLinkStyle
    Text(
        text = buildAnnotatedString {
            val type = if (audio) "Aufnahme" else "Foto"
            append("$type: ")
            if (copyright.authorUrl != null) {
                withLink(LinkAnnotation.Url(copyright.authorUrl, linkStyles)) {
                    append(copyright.author)
                }
            } else {
                append(copyright.author)
            }
            append("\nQuelle: ")
            if (OFFLINE_SOURCES.any { copyright.url.contains(it) }) {
                append("${copyright.sourceName} (dauerhaft offline)")
            } else {
                withLink(LinkAnnotation.Url(copyright.url, linkStyles)) {
                    append(copyright.sourceName)
                }
            }
            append("\nLizenz: ")
            append(licenceToLink(copyright.license, linkStyles))
            append(".")
        },
        style = MaterialTheme.typography.labelSmall.copy(
            color = if (isOnCard) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
    )
}