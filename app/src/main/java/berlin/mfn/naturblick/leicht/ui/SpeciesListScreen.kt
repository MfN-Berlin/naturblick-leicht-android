/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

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

fun Modifier.pulsingStars(
    starCount: Int = 10,
    starPoints: Int = 4,                       // 4 = sharp "sparkle" twinkle, 5 = classic star
    innerRadiusRatio: Float = 0.35f,            // smaller = sharper/thinner points
    starSizeRange: ClosedFloatingPointRange<Float> = 5f..12f, // in dp
    orbitPadding: Dp = 6.dp,                    // gap between content edge and star centers
    orbitJitter: Dp = 6.dp,                     // per-star fixed variance so the ring looks organic
    silverBase: Color = Color(0xFFB8B8C2),      // resting silver
    silverGlow: Color = Color(0xFFF5F7FF),      // brightened silver/white at peak glow
    pulseDurationMillis: Int = 1400,
    seed: Long = 0L                             // fix this for a stable layout across recompositions
): Modifier = composed {
    val specs = remember(starCount, seed) {
        val rnd = Random(seed.takeIf { it != 0L } ?: System.nanoTime())
        List(starCount) {
            StarSpec(
                angleDeg = (360f / starCount) * it + rnd.nextFloat() * 10f - 5f,
                distanceFactor = 1f + rnd.nextFloat() * 0.15f,
                baseSizeDp = starSizeRange.start + rnd.nextFloat() * (starSizeRange.endInclusive - starSizeRange.start),
                phaseOffset = rnd.nextFloat() * (2 * PI).toFloat(),
                speedFactor = 0.75f + rnd.nextFloat() * 0.5f,
                rotationDeg = rnd.nextFloat() * 360f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "pulsingStars")
    val time by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(pulseDurationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "time"
    )

    this.drawWithContent {
        drawContent()

        val baseRadius = size.minDimension / 2f
        val paddingPx = orbitPadding.toPx()
        val jitterPx = orbitJitter.toPx()
        val center = Offset(size.width / 2f, size.height / 2f)

        specs.forEach { spec ->
            // 0..1 pulse value, phase-shifted per star so they twinkle out of sync
            val brightness = (sin(time * spec.speedFactor + spec.phaseOffset) + 1f) / 2f

            // fixed per-star offset from a perfect ring, derived from its own phase (stays stable)
            val distance =
                baseRadius * spec.distanceFactor + paddingPx + jitterPx * sin(spec.phaseOffset)
            val angleRad = Math.toRadians(spec.angleDeg.toDouble())
            val starCenter = Offset(
                x = center.x + distance * cos(angleRad).toFloat(),
                y = center.y + distance * sin(angleRad).toFloat()
            )

            val color = lerp(silverBase, silverGlow, brightness)
            val sizePx = (spec.baseSizeDp * (0.85f + 0.3f * brightness)).dp.toPx()

            // soft glow halo behind the star (no BlurMaskFilter/RenderEffect needed -> works on all API levels)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(color.copy(alpha = 0.55f * brightness), Color.Transparent),
                    center = starCenter,
                    radius = sizePx * 2.5f
                ),
                radius = sizePx * 2.5f,
                center = starCenter
            )

            // crisp star/sparkle shape on top
            drawStarShape(
                center = starCenter,
                outerRadius = sizePx,
                innerRadius = sizePx * innerRadiusRatio,
                rotationDeg = spec.rotationDeg,
                points = starPoints,
                color = color,
                alpha = 0.75f + 0.25f * brightness
            )
        }
    }
}

private data class StarSpec(
    val angleDeg: Float,
    val distanceFactor: Float,
    val baseSizeDp: Float,
    val phaseOffset: Float,
    val speedFactor: Float,
    val rotationDeg: Float
)

private fun DrawScope.drawStarShape(
    center: Offset,
    outerRadius: Float,
    innerRadius: Float,
    rotationDeg: Float,
    color: Color,
    alpha: Float,
    points: Int
) {
    val path = Path()
    val totalPoints = points * 2
    val angleStep = PI / points

    for (i in 0 until totalPoints) {
        val radius = if (i % 2 == 0) outerRadius else innerRadius
        val angle = angleStep * i - PI / 2 + Math.toRadians(rotationDeg.toDouble())
        val x = center.x + (radius * cos(angle)).toFloat()
        val y = center.y + (radius * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()

    drawPath(path = path, color = color, alpha = alpha)
}


fun Modifier.spikyBorder(
    color: Color,
    foo: Float,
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
        val imoved = i + foo
        val angle = (imoved * Math.PI / spikeCount).toFloat()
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
            if (species.name == "Ahorn") {
                Image(
                    painterResource(species.imageResourceIdSq),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .aspectRatio(1f)
                        .fillMaxWidth()
                        .then(
                            Modifier
                                .pulsingStars()

                        )
                        .clip(CircleShape)
                )
            } else {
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

                                val infiniteTransition2 =
                                    rememberInfiniteTransition(label = "spiky-rotation")
                                val foo by infiniteTransition2.animateFloat(
                                    initialValue = 0f,
                                    targetValue = (40 * 2).toFloat(),
                                    animationSpec = infiniteRepeatable(
                                        animation = tween(
                                            durationMillis = 13000,
                                            easing = LinearEasing
                                        ),
                                        repeatMode = RepeatMode.Restart
                                    ),
                                    label = "foo"
                                )

                                Modifier
                                    .border(2.dp, color, CircleShape)
                                    .spikyBorder(color = color, foo = foo)
                            } else {
                                Modifier
                            }
                        )
                        .clip(CircleShape)
                )
            }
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
