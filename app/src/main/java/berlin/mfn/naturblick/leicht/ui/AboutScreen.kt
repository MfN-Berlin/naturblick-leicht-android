/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import berlin.mfn.naturblick.leicht.BuildConfig
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.lebenshilfeColor
import berlin.mfn.naturblick.leicht.ui.theme.logoSize
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val aboutTitle = "Über uns"

private const val developedAtMuseum = "Diese App wurde am Museum für Naturkunde Berlin"
private const val developedByTeam = "vom Team Naturblick"
private const val developedEnd = "entwickelt."

private const val cooperationIntro = "Die App entstand in Zusammen-Arbeit mit dem"
private const val cooperationOffice = "Büro für Leichte Sprache"
private const val cooperationLebenshilfe = "der Lebenshilfe Braunschweig"

private const val cooperationTintum =
    "Tintum GbR Webdesign, Print & Barrierefreiheit unterstützte die App beim Design."

private const val appDownload = "Du kannst dir auch die Naturblick App"
private const val appDownloadEnd = "runterladen."
private const val appNotEasyLanguageStart = "Die Naturblick App ist"
private const val appNotEasyLanguageNot = "nicht"
private const val appNotEasyLanguageEnd = "in Leichter Sprache."

private const val museumUrl = "https://www.museumfuernaturkunde.berlin/"
private const val naturblickUrl = "https://naturblick.museumfuernaturkunde.berlin/"
private const val lebenshilfeUrl =
    "https://www.lebenshilfe-braunschweig.de/informieren/dienstleistungen/#buero-fuer-leichte-sprache"
private const val naturblickAppUrl =
    "https://play.google.com/store/apps/details?id=com.mfn_berlin_stadtnatur_entdecken.naturblick"

private const val museumLink = "museumLink"
private const val naturblickLink = "naturblickLink"
private const val lebenshilfeLink = "lebenshilfeLink"
private const val naturblickAppLink = "naturblickAppLink"
private const val lebenshilfeLogo = "lebenshilfeLogo"

@Composable
fun AboutScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
    val layoutConfig = LocalLayoutConfig.current

    val inlineContent = mapOf(
        museumLink to inlineLink(museumUrl, "Webseite vom Museum für Naturkunde öffnen"),
        naturblickLink to inlineLink(naturblickUrl, "Webseite von Naturblick öffnen"),
        lebenshilfeLink to inlineLink(
            lebenshilfeUrl,
            "Webseite von der Lebenshilfe Braunschweig öffnen"
        ),
        naturblickAppLink to inlineLink(naturblickAppUrl, "Naturblick App im Play Store öffnen"),
        lebenshilfeLogo to inlineIcon(size = 33.sp) {
            Icon(
                painter = painterResource(R.drawable.lebenshilfe),
                contentDescription = null,
                tint = lebenshilfeColor,
                modifier = Modifier.fillMaxSize()
            )
        }
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
    ) {
        DefaultHeaderLayout(
            iconId = null,
            ttsModel = ttsModel,
            title = aboutTitle,
            tts = buildString {
                appendLine(aboutTitle)
                appendLine("$developedAtMuseum $developedByTeam $developedEnd")
                appendLine("$cooperationIntro $cooperationOffice $cooperationLebenshilfe $cooperationTintum.")
                appendLine("$appDownload $appDownloadEnd")
                append("$appNotEasyLanguageStart $appNotEasyLanguageNot $appNotEasyLanguageEnd")
            }
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(layoutConfig.defaultPadding),
                verticalArrangement = Arrangement.spacedBy(layoutConfig.doublePadding)
            ) {
                MuseumInfo(inlineContent)
                EasyText(
                    buildAnnotatedString {
                        appendLine(cooperationIntro)
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("$cooperationOffice ")
                        }
                        appendInlineContent(lebenshilfeLink, "[link]")
                        append(" $cooperationLebenshilfe ")
                        appendInlineContent(lebenshilfeLogo, "[Lebenshilfe]")
                        append(".")
                    },
                    inlineContent = inlineContent
                )
                EasyText(cooperationTintum)
                EasyText(
                    buildAnnotatedString {
                        append(appDownload)
                        appendInlineContent(naturblickAppLink, "[link]")
                        appendLine(appDownloadEnd)
                        append("$appNotEasyLanguageStart ")
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append(appNotEasyLanguageNot)
                        }
                        append(" $appNotEasyLanguageEnd")
                    },
                    inlineContent = inlineContent
                )
                Text(
                    text = buildAnnotatedString {
                        appendLine("App-Version: ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                        append("Fehlermeldungen an ")
                        withLink(
                            LinkAnnotation.Url(
                                feedbackMailUrl("Fehlermeldung"),
                                TextLinkStyles(
                                    SpanStyle(
                                        color = LocalContentColor.current,
                                        textDecoration = TextDecoration.Underline
                                    )
                                )
                            )
                        ) {
                            append("naturblick@mfn.berlin")
                        }
                    },
                    style = MaterialTheme.typography.bodySmall
                )
                IconButton(
                    text = back,
                    resourceId = R.drawable.arrow_back_24px,
                    onClick = toStart,
                    colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
                )
            }
        }
    }
}

@Composable
private fun MuseumInfo(inlineContent: Map<String, InlineTextContent>) {
    EasyText(
        buildAnnotatedString {
            append("$developedAtMuseum ")
            appendInlineContent(museumLink, "[link]")
            append(" $developedByTeam ")
            appendInlineContent(naturblickLink, "[link]")
            append(developedEnd)
        },
        inlineContent = inlineContent
    )
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_museum_logo_dark),
            contentDescription = null,
            modifier = Modifier.height(logoSize)
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_logo),
                contentDescription = null,
                modifier = Modifier
                    .width(ButtonDefaults.ExtraLargeIconSize)
                    .aspectRatio(405f / 228f)
            )
            Text(
                text = "Naturblick",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

private fun inlineIcon(
    size: TextUnit = 32.sp,
    content: @Composable () -> Unit
) = InlineTextContent(
    Placeholder(
        width = size,
        height = size,
        placeholderVerticalAlign = PlaceholderVerticalAlign.Center
    )
) {
    content()
}

private fun inlineLink(url: String, description: String) = inlineIcon {
    val uriHandler = LocalUriHandler.current
    Icon(
        imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
        contentDescription = description,
        modifier = Modifier.clickable(role = Role.Button) { uriHandler.openUri(url) }
    )
}
