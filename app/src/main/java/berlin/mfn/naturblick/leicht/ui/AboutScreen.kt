/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.startNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.iconRowPadding
import berlin.mfn.naturblick.leicht.ui.theme.lebenshilfeColor
import berlin.mfn.naturblick.leicht.ui.theme.logoSize
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val title = "Über uns"

const val naturblickLink =
    "https://naturblick.museumfuernaturkunde.berlin/"
const val naturblickAppLink =
    "https://play.google.com/store/apps/details?id=com.mfn_berlin_stadtnatur_entdecken.naturblick"

const val mfnLink =
    "https://www.museumfuernaturkunde.berlin"

const val textOfMuseum = "Diese App wurde am Museum für Naturkunde Berlin"
const val textOfMuseum2 = "vom Team Naturblick entwickelt."

val textSupport = buildAnnotatedString {
    appendLine("Die App entstand in Zusammenarbeit mit dem")
    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("Büro für Leichte Sprache")
    }
    append("von der Lebenshilfe Braunschweig.")
}

const val textNeedMore =
    "Du kannst dir auch die Naturblick App"
const val textNaturblickApp1 = "runterladen.\nDie Naturblick App ist "
const val textNaturblickApp2 = " in Leichter Sprache."

private const val urlLebenshilfe =
    "https://www.lebenshilfe-braunschweig.de/informieren/dienstleistungen/#buero-fuer-leichte-sprache"

@Composable
fun AboutScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
    val layoutConfig = LocalLayoutConfig.current
    val context = LocalContext.current
    val inlineContent = getInlineContentPlaystoreLink(context)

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
                appendLine(title)
                append(textOfMuseum)
                appendLine("Naturblick")
                append(textSupport)
                appendLine("Lebenshilfe Braunschweig")
            }
        )
        Div(title, buildAnnotatedString {
            append(textOfMuseum)
        }, layoutConfig)

        MfnBadge(layoutConfig, context)

        EasyText(textOfMuseum2)

        NaturblickBadge(layoutConfig, context)

        EasyText(textSupport)

        LebenshilfeBadge(layoutConfig, context)

        Spacer(modifier = Modifier.height(8.dp))
        EasyText(
            buildAnnotatedString {
                append(textNeedMore)
                appendInlineContent("linkIcon", "[link]")
                append(textNaturblickApp1)
                withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
                    append("nicht")
                }
                append(textNaturblickApp2)
            },

            inlineContent = inlineContent
        )
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}

@Composable
private fun MfnBadge(
    layoutConfig: LayoutConfig,
    context: Context
) {
    Card(modifier = Modifier) {
        Row(
            modifier = Modifier
                .padding(layoutConfig.defaultPadding)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_museum_logo_dark),
                contentDescription = null,
                modifier = Modifier
                    .height(logoSize)
            )
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                contentDescription = null,
                modifier = Modifier
                    .size(ButtonDefaults.LargeIconSize)
                    .clickable {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            mfnLink.toUri()
                        )
                        context.startActivity(intent)
                    }
            )
        }
    }
}

@Composable
private fun NaturblickBadge(
    layoutConfig: LayoutConfig,
    context: Context
) {
    Card(modifier = Modifier) {
        Row(
            modifier = Modifier
                .padding(layoutConfig.defaultPadding)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(iconRowPadding),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_logo),
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.ExtraLargeIconSize)
                )
                Text(
                    text = "Naturblick",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

            }
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                contentDescription = null,
                modifier = Modifier
                    .size(ButtonDefaults.LargeIconSize)
                    .clickable {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            naturblickAppLink.toUri()
                        )
                        context.startActivity(intent)
                    }
            )
        }
    }
}


@Composable
private fun LebenshilfeBadge(
    layoutConfig: LayoutConfig,
    context: Context
) {
    Card {
        Column(modifier = Modifier.padding(layoutConfig.defaultPadding)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Lebenshilfe",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                    contentDescription = null,
                    modifier = Modifier
                        .size(ButtonDefaults.LargeIconSize)
                        .clickable {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                urlLebenshilfe.toUri()
                            )
                            context.startActivity(intent)
                        }
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(iconRowPadding),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BodyText("Braunschweig")
                Icon(
                    painter = painterResource(R.drawable.lebenshilfe),
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.LargeIconSize),
                    tint = lebenshilfeColor
                )
            }
        }
    }
}

@Composable
private fun getInlineContentPlaystoreLink(context: Context): Map<String, InlineTextContent> = mapOf(
    "linkIcon" to InlineTextContent(
        Placeholder(
            width = 32.sp,
            height = 32.sp,
            placeholderVerticalAlign = PlaceholderVerticalAlign.Center
        )
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
            contentDescription = null,
            modifier = Modifier.clickable {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    naturblickAppLink.toUri()
                )
                context.startActivity(intent)
            }
        )
    }
)