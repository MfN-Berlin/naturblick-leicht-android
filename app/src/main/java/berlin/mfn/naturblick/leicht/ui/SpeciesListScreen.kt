/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.speciesListNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.black
import berlin.mfn.naturblick.leicht.ui.theme.flowRowVerticalPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconRowPadding
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFunInit
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlin.math.cos
import kotlin.math.sin

fun summerText(season: Season): String {
    return buildString {
        append("Hier sind Tiere und Pflanzen, die du im ${season.gername} entdecken kannst.")
    }
}

fun speciesListTts(season: Season): String {
    return buildString {
        appendLine(speciesListNavTitle)
        appendLine(summerText(season))
        append("Drücke auf die Tier und Pflanzenbilder für mehr Informationen.")
    }
}

fun Modifier.spikyBorder(
    color: Color,
    strokeWidth: Dp = 2.dp,
    spikeCount: Int = 40,
    spikeHeight: Dp = 4.dp
): Modifier = this.drawWithContent {
    drawContent()

    val strokePx = strokeWidth.toPx()
    val spikeHeightPx = spikeHeight.toPx()
    val baseRadius = size.minDimension / 2f - (strokePx / 2f + strokePx)
    val center = Offset(size.width / 2f, size.height / 2f)

    val path = Path()
    val totalPoints = spikeCount * 2
    for (i in 0 until totalPoints) {
        val angle = (i * Math.PI / spikeCount).toFloat()
        val radius = if (i % 2 == 0) baseRadius + spikeHeightPx else baseRadius
        val x = center.x + radius * cos(angle)
        val y = center.y + radius * sin(angle)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()

    drawPath(path, color = color, style = Stroke(width = strokePx))
}

@Composable
fun SpeciesCard(
    speciesId: Int,
    light: Boolean = false,
    isObserved: Boolean,
    openSpeciesPortrait: (Int) -> Unit,
    openFieldbookPortrait: (Int) -> Unit
) {
    val species = speciesList.find { it.id == speciesId }!!
    val paddingsAndColumns = LocalLayoutConfig.current
    Column(
        verticalArrangement = Arrangement.spacedBy(paddingsAndColumns.halfPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = {
                if (isObserved) openFieldbookPortrait(speciesId) else openSpeciesPortrait(
                    speciesId
                )
            })
    ) {
        if (!isObserved) {
            Image(
                painterResource(species.imageResourceIdSq),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxWidth()
                    .then(
                        if (species.isDifficult) {

                            val infiniteTransition = rememberInfiniteTransition()

                            val color by infiniteTransition.animateColor(
                                initialValue = signalDarkFunInit,
                                targetValue = signalDarkFun,
                                animationSpec =
                                    infiniteRepeatable(
                                        animation = tween(1000, easing = LinearEasing),
                                        repeatMode = RepeatMode.Reverse,
                                    ),
                            )

                            Modifier
                                .border(2.dp, color, CircleShape)
                                .spikyBorder(color = color)
                        } else {
                            Modifier
                        }
                    )
                    .clip(CircleShape)
            )
        } else {
            Image(
                painterResource(R.drawable.star_filled),
                contentDescription = null,
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxWidth()
            )
        }
        Text(
            species.name,
            color = if (light) black else if (isObserved) signalDarkFun else white,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics {
                contentDescription =
                    if (isObserved) "${species.name}, entdeckt" else species.name
            }
        )
    }
}


@Composable
fun Counter(viewModel: FieldbookViewModel, currentSeason: Season) {
    val count by viewModel.obsCount(currentSeason).collectAsState(0)
    val total = speciesList.filter { it.season == (currentSeason) }.size

    FlowRow(
        itemVerticalAlignment = Alignment.CenterVertically,
        verticalArrangement = Arrangement.spacedBy(flowRowVerticalPadding)
    ) {
        repeat(count) {
            Icon(
                painter = painterResource(R.drawable.star_small),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.padding(horizontal = iconRowPadding)
            )
        }
        repeat(total - count) {
            Icon(
                painter = painterResource(R.drawable.star),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.padding(horizontal = iconRowPadding)
            )
        }
        Spacer(modifier = Modifier.width(iconRowPadding))
        Text(
            text = "$count von $total entdeckt",
            style = MaterialTheme.typography.bodyMediumEmphasized,
            fontWeight = FontWeight.Bold
        )
    }
}


@Composable
fun SpeciesListScreen(
    ttsModel: TTSViewModel,
    viewModel: FieldbookViewModel,
    seasonViewModel: SeasonViewModel,
    onNavigateToSpeciesPortrait: (Int) -> Unit,
    onNavigateToFieldbookPortrait: (Int) -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val observations by viewModel.observations.collectAsState(emptyList())
    val layoutConfig = LocalLayoutConfig.current
    val currentSeason by seasonViewModel.season.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
    ) {
        DefaultHeaderLayout(
            iconId = R.drawable.bird24,
            ttsModel = ttsModel,
            title = speciesListNavTitle,
            tts = speciesListTts(currentSeason),
            subtitle = summerText(currentSeason)
        )

        Counter(viewModel, currentSeason)
        GridLayout(
            orientation = orientation,
            modifier = if (orientation == ORIENTATION_LANDSCAPE)
                Modifier.padding(layoutConfig.defaultPadding)
            else
                Modifier.padding(vertical = layoutConfig.defaultPadding),
            items = speciesList.filter { it.season == currentSeason }.map { s ->
                {
                    SpeciesCard(
                        s.id,
                        isObserved = observations.find { it.speciesId == s.id } != null,
                        openSpeciesPortrait = onNavigateToSpeciesPortrait,
                        openFieldbookPortrait = onNavigateToFieldbookPortrait)
                }
            }
        )
    }
}
