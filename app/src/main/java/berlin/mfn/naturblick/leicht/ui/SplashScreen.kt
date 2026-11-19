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
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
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
                    "Starte im ${season.value.gername}",
                    R.drawable.bird24,
                    onClick = { onNavigateToSpeciesList(season.value) },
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
            val footerLinks = listOf(
                feedbackTitle to onNavigateToFeedback,
                aboutTitle to onNavigateToAbout,
                impressumTitle to onNavigateToCopyright,
                accessibilityTitle to onNavigateToAccessibility,
                privacyTitle to onNavigateToPrivacy
            )
            FooterLinks(footerLinks)
        }
    }
}

@Composable
private fun Section(spacing: Dp, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(spacing),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

/**
 * Lays out the footer links centered in wrapping lines, with a "|" separator
 * only between links that share a line (no separator at a line break).
 */
@Composable
private fun FooterLinks(links: List<Pair<String, () -> Unit>>) {
    val layoutConfig = LocalLayoutConfig.current
    Layout(
        modifier = Modifier.fillMaxWidth(),
        content = {
            links.forEach { (title, onClick) -> FooterLink(title, onClick) }
            repeat(links.size - 1) {
                Text(
                    text = "|",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(horizontal = layoutConfig.halfPadding)
                        .clearAndSetSemantics { }
                )
            }
        }
    ) { measurables, constraints ->
        val looseConstraints = constraints.copy(minWidth = 0, minHeight = 0)
        val items = measurables.take(links.size).map { it.measure(looseConstraints) }
        val separators = measurables.drop(links.size).map { it.measure(looseConstraints) }
        val separatorWidth = separators.firstOrNull()?.width ?: 0
        val maxWidth = constraints.maxWidth

        // Greedy line breaking: each line is a list of item indices.
        val lines = mutableListOf(mutableListOf<Int>())
        var lineWidth = 0
        items.forEachIndexed { index, item ->
            val current = lines.last()
            val needed = if (current.isEmpty()) item.width else separatorWidth + item.width
            if (current.isNotEmpty() && lineWidth + needed > maxWidth) {
                lines.add(mutableListOf(index))
                lineWidth = item.width
            } else {
                current.add(index)
                lineWidth += needed
            }
        }

        val lineHeights = lines.map { line ->
            line.maxOf { index ->
                maxOf(items[index].height, separators.getOrNull(index)?.height ?: 0)
            }
        }
        val width = if (constraints.hasBoundedWidth) maxWidth else lines.maxOf { line ->
            line.sumOf { items[it].width } + (line.size - 1) * separatorWidth
        }
        val height = lineHeights.sum()

        layout(width, height) {
            var y = 0
            lines.forEachIndexed { lineIndex, line ->
                val lineHeight = lineHeights[lineIndex]
                val contentWidth =
                    line.sumOf { items[it].width } + (line.size - 1) * separatorWidth
                var x = (width - contentWidth) / 2
                line.forEachIndexed { position, index ->
                    val item = items[index]
                    item.placeRelative(x, y + (lineHeight - item.height) / 2)
                    x += item.width
                    if (position < line.lastIndex) {
                        val separator = separators[index]
                        separator.placeRelative(x, y + (lineHeight - separator.height) / 2)
                        x += separator.width
                    }
                }
                y += lineHeight
            }
        }
    }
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