/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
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
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.feature
import berlin.mfn.naturblick.leicht.ui.theme.flowRowVerticalPadding
import berlin.mfn.naturblick.leicht.ui.theme.logoSize
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import java.time.LocalDate
import java.time.Month

val headline = "Schön, dass du da bist."


val t1 = buildAnnotatedString {
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        append("Entdecke ")
    }
    append("Tiere und Pflanzen in deiner Umgebung.")
}

val t2 = buildAnnotatedString {
    appendLine("Wenn du ein Tier oder eine Pflanze entdeckt hast,")
    append("wird deine Entdeckung im ")
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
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

val otherSeasons = "Entdecke eine andere Jahresezeit"

fun tts(todaySeason: Season, currentSeason: Season): String {
    return buildString {
        appendLine(headline)
        appendLine(t1)
        appendLine(t2)
        appendLine(t3(todaySeason))
        append("Drücke auf den grünen Knopf und starte deine Entdeckung im ${currentSeason.gername}.")
        appendLine("Möchtest du eine andere Jahreszeit entdecken?")
        appendLine("Dann drücke auf:")
        appendLine("${Season.SPRING.gername}, ${Season.SUMMER.gername}, ${Season.AUTUMN.gername} oder ${Season.WINTER.gername}")
    }
}

@Composable
fun SeasonButton(
    season: Season,
    seasonViewModel: SeasonViewModel,
    todaySeason: Season,
    currentSeason: Season,
    onNavigateToSpeciesList: (Season) -> Unit
) {
    Button(
        {
            seasonViewModel.setSeason(season)
            onNavigateToSpeciesList(season)
        },
        colors = if (currentSeason == season) buttonColors(containerColor = feature) else buttonColors(),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (season == todaySeason) {
                Text(season.gername, fontWeight = FontWeight.Black)
            } else {
                Text(season.gername)
            }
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
    onNavigateToAbout: () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current

    val today = LocalDate.now()
    val todaySeason = when (today.month.value) {
        in Month.MARCH.value..Month.MAY.value -> Season.SPRING
        in Month.JUNE.value..Month.AUGUST.value -> Season.SUMMER
        in Month.SEPTEMBER.value..Month.NOVEMBER.value -> Season.AUTUMN
        else -> Season.WINTER
    }

    val season = seasonViewModel.season.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .verticalScroll(rememberScrollState())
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
            verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Headline(text = headline)
            EasyText(t1)
            EasyText(t2)
            Spacer(modifier = Modifier.height(layoutConfig.defaultPadding))
            EasyText(t3(todaySeason = todaySeason))
            IconButton(
                "Starte deine Entdeckung im ${season.value.gername}",
                R.drawable.bird24,
                onClick = { onNavigateToSpeciesList(season.value) },
                colors = buttonColors(containerColor = customColorButton)
            )
            Spacer(Modifier.height(flowRowVerticalPadding))
            Headline(
                text = otherSeasons,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(layoutConfig.halfPadding)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                horizontalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
                verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
            ) {
                item {
                    SeasonButton(
                        Season.SPRING,
                        seasonViewModel,
                        todaySeason,
                        season.value,
                        onNavigateToSpeciesList
                    )
                }
                item {
                    SeasonButton(
                        Season.SUMMER,
                        seasonViewModel,
                        todaySeason,
                        season.value,
                        onNavigateToSpeciesList
                    )
                }
                item {
                    SeasonButton(
                        Season.AUTUMN,
                        seasonViewModel,
                        todaySeason,
                        season.value,
                        onNavigateToSpeciesList
                    )
                }
                item {
                    SeasonButton(
                        Season.WINTER,
                        seasonViewModel,
                        todaySeason,
                        season.value,
                        onNavigateToSpeciesList
                    )
                }
            }
        }

        FlowRow(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TextButton(
                onClick = (onNavigateToCopyright),
                modifier = Modifier.padding(ButtonDefaults.SmallContentPadding)
            ) {
                Text("Impressum",
                    style = MaterialTheme.typography.labelMedium,
                    lineHeight = MaterialTheme.typography.labelMedium.lineHeight)
            }
            TextButton(
                onNavigateToAccessibility,
                modifier = Modifier.padding(ButtonDefaults.SmallContentPadding)
            ) {
                Text("Barriere-Freiheit",
                    style = MaterialTheme.typography.labelMedium,
                    lineHeight = MaterialTheme.typography.labelMedium.lineHeight)
            }
            TextButton(
                onNavigateToPrivacy,
                modifier = Modifier.padding(ButtonDefaults.SmallContentPadding)
            ) {
                Text("Datenschutz",
                    style = MaterialTheme.typography.labelMedium,
                    lineHeight = MaterialTheme.typography.labelMedium.lineHeight)
            }
            TextButton(
                onNavigateToAbout,
                modifier = Modifier.padding(ButtonDefaults.SmallContentPadding)
            ) {
                Text("Über",
                    style = MaterialTheme.typography.labelMedium,
                    lineHeight = MaterialTheme.typography.labelMedium.lineHeight)
            }
        }
    }
}