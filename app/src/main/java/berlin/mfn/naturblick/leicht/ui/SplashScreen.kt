/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.flowRowVerticalPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconRowPadding
import berlin.mfn.naturblick.leicht.ui.theme.logoSize
import berlin.mfn.naturblick.leicht.ui.theme.sleep100
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val headline = "Schön, dass du da bist."


val t1 = buildAnnotatedString {
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Bold)
    ) {
        append("Entdecke ")
    }
    append("Tiere und Pflanzen in deiner Umgebung.")
}

val t2 = buildAnnotatedString {
    appendLine("Wenn du ein Tier oder eine Pflanze entdeckt hast,")
    append("wird deine Entdeckung im ")
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Bold)
    ) {
        append("Natur-Buch ")
    }
    append("gespeichert.")
}

fun t3(todaySeason: Season): AnnotatedString {
    return buildAnnotatedString {
        append("Es ist gerade ${todaySeason.gername}.")
    }
}

const val otherSeasons = "Starte in einer anderen Jahres-Zeit"

const val yourOpinion = "Wie findest du die App?"
const val yourOpinionAction = "Sag es uns"

fun tts(todaySeason: Season, currentSeason: Season): String {
    return buildString {
        appendLine(headline)
        appendLine(t1)
        appendLine(t2)
        appendLine(t3(todaySeason))
        append("Drücke auf den grünen Knopf und starte im ${currentSeason.gername}.")
        appendLine("Möchtest du eine andere Jahreszeit entdecken?")
        appendLine("Dann drücke auf:")
        appendLine("${Season.SPRING.gername}, ${Season.SUMMER.gername}, ${Season.AUTUMN.gername} oder ${Season.WINTER.gername}")
        appendLine(yourOpinion)
        appendLine("Dann drücke auf $yourOpinionAction")
    }
}

@Composable
fun SeasonButton(
    season: Season,
    seasonViewModel: SeasonViewModel,
    onNavigateToSpeciesList: (Season) -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        {
            seasonViewModel.setSeason(season)
            onNavigateToSpeciesList(season)
        },
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                season.gername,
                modifier = Modifier.weight(1f, fill = false)
            )
            Icon(
                painter = painterResource(season.iconId), contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.SmallIconSize),
                tint = Color.Unspecified
            )
        }
    }
}


@Composable
fun SplashScreen(
    ttsModel: TTSViewModel,
    seasonViewModel: SeasonViewModel,
    onNavigateToSpeciesList: (Season) -> Unit,
    onNavigateToPrivacy: () -> Unit,
    onNavigateToCopyright: () -> Unit,
    onNavigateToAccessibility: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToFeedback: () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current

    val todaySeason = Season.today()

    val season = seasonViewModel.season.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .verticalScroll(rememberScrollState())
            .padding(bottom = layoutConfig.defaultPadding)
    ) {
        Box {
            Image(
                painter = painterResource(id = if (orientation == ORIENTATION_LANDSCAPE) R.drawable.rotkehlchen_2_4_1 else R.drawable.rotkehlchen_2_pan),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.FillWidth
            )
            FlowRow(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = layoutConfig.edgePadding)
                    .statusBarsPadding()
                    .padding(top = layoutConfig.defaultPadding)
                    .align(Alignment.TopCenter)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_museum_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .height(logoSize)
                )
                TTSButton(
                    tts(todaySeason, currentSeason = season.value),
                    ttsModel,
                    alwaysShowFull = true
                )
            }
        }
        Spacer(modifier = Modifier.height(layoutConfig.defaultPadding))
        Column(
            modifier = Modifier
                .padding(
                    horizontal = layoutConfig.edgePadding,
                ),
            verticalArrangement = Arrangement.spacedBy(layoutConfig.doublePadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Section(layoutConfig.halfPadding) {
                Headline(text = headline)
                EasyText(t1)
                EasyText(t2)
            }

            Section(layoutConfig.halfPadding) {
                EasyText(t3(todaySeason = todaySeason))
                Spacer(Modifier.height(flowRowVerticalPadding))
                IconButton(
                    "Starte im ${todaySeason.gername}",
                    R.drawable.bird24,
                    onClick = {
                        seasonViewModel.setSeason(todaySeason)
                        onNavigateToSpeciesList(todaySeason)
                    },
                    colors = buttonColors(containerColor = customColorButton)
                )
            }

            Spacer(Modifier.height(flowRowVerticalPadding))
            Section(spacing = layoutConfig.defaultPadding) {
                BodyText(
                    text = otherSeasons
                )
                listOf(
                    Season.SPRING to Season.SUMMER,
                    Season.AUTUMN to Season.WINTER
                ).forEach { (first, second) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
                    ) {
                        listOf(first, second).forEach { s ->
                            SeasonButton(
                                s,
                                seasonViewModel,
                                onNavigateToSpeciesList,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(flowRowVerticalPadding))
            Section(spacing = layoutConfig.halfPadding) {
                EasyText(yourOpinion)
                Spacer(Modifier.height(flowRowVerticalPadding))
                IconButton(
                    yourOpinionAction,
                    R.drawable.feedback,
                    onClick = { onNavigateToFeedback() },
                    colors = buttonColors(containerColor = sleep100)
                )
            }
            Spacer(Modifier.height(flowRowVerticalPadding))
            Section(spacing = layoutConfig.halfPadding) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FooterLink(impressumTitle, onNavigateToCopyright)
                    FooterLink(accessibilityTitle, onNavigateToAccessibility)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FooterLink(privacyTitle, onNavigateToPrivacy)
                    FooterLink(aboutTitle, onNavigateToAbout)
                }
            }
        }
    }
}

@Composable
fun Section(
    spacing: Dp,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(spacing),
        horizontalAlignment = horizontalAlignment,
        content = content
    )
}


@Composable
private fun FooterLink(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .clickable(role = Role.Button, onClick = onClick)
            .padding(vertical = iconRowPadding)
    )
}