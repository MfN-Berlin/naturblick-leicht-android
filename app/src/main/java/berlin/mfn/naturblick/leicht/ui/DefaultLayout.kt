/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.R
import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.data.Copyright
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.sleep500

private val linkStyles = TextLinkStyles(
                    style = SpanStyle(color = sleep500,
                        textDecoration = TextDecoration.Underline),
                )

private fun licenceToLink(licence: String): AnnotatedString {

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
            withLink(LinkAnnotation.Url("https://creativecommons.org/publicdomain/zero/1.0", linkStyles)) {
                append(licence)
            }
        }
    else if (l.contains("cc") && l.contains("by"))
        buildAnnotatedString {
            withLink(LinkAnnotation.Url("https://creativecommons.org/licenses/by${sa(l)}/${version(l)}", linkStyles)) {
                append(licence)
            }
        }
    else
        buildAnnotatedString { append(licence) }
}
@Composable
private fun LeftImage(image: Int, copyright: Copyright, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Image(
            painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .clip(MaterialTheme.shapes.medium)
                .aspectRatio(4f / 3f)
        )
        Text(
            text = buildAnnotatedString {
                withLink(LinkAnnotation.Url(copyright.url, linkStyles)) {
                    append("Foto")
                }
                append(" von ")
                if (copyright.authorUrl != null) {
                    withLink(LinkAnnotation.Url(copyright.authorUrl, linkStyles)) {
                        append(copyright.author)
                    }
                } else {
                    append(copyright.author)
                }
                append(" ")
                append(licenceToLink(copyright.license))

            },
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun DefaultLayout(
    modifier: Modifier = Modifier,
    leftImage: Int,
    leftImageCopyright: Copyright,
    right: @Composable () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            LeftImage(leftImage, leftImageCopyright, modifier = Modifier.weight(1f, fill = false))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                right()
            }
        }
    } else {
        Column(
            modifier = modifier, verticalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            LeftImage(leftImage, leftImageCopyright)
            Column {
                right()
            }
        }
    }
}