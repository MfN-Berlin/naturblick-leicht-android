/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

data class Particle(val dx: Float, val dy: Float, val color: Color) {
    constructor(orientation: Int) : this(
        if (orientation == ORIENTATION_LANDSCAPE) (Random.nextFloat() * 20 - 10) * 3 else (Random.nextFloat() * 20 - 10) * 2,
        if (orientation == ORIENTATION_LANDSCAPE) -(Random.nextFloat() * 20) * 1.5f else -(Random.nextFloat() * 20) * 2,
        Color(
            Random.nextInt()
        )
    )
}

val StarSize = 24.dp

@Composable
fun Confetti() {
    val timeAnimatable = remember {
        Animatable(0f)
    }
    val orientation = LocalConfiguration.current.orientation
    val particles = List(150) { Particle(orientation) }
    val centerStarPainter = painterResource(R.drawable.star_filled)
    val painter = painterResource(R.drawable.star_filled)
    Canvas(modifier = Modifier.size(1.dp)) {
        val t = timeAnimatable.value
        if (t < 50) {
            particles.forEach { p ->
                val pos = center + Offset(
                    p.dx * t,
                    p.dy * t + exp(t / 5f)
                )
                translate(
                    left = pos.x - StarSize.toPx() / 2f,
                    top = pos.y - StarSize.toPx() / 2f
                ) {
                    with(painter) {
                        draw(
                            size = Size(StarSize.toPx(), StarSize.toPx()),
                            colorFilter = ColorFilter.tint(p.color)
                        )
                    }
                }
            }
        }
        if (t < 25) {
            with(centerStarPainter) {
                scale(sin((t / 25) * PI).toFloat(), center) {
                    translate(
                        left = center.x - (StarSize.toPx() * 20) / 2f,
                        top = center.y - (StarSize.toPx() * 20) / 2f
                    ) {
                        draw(
                            size = Size(StarSize.toPx() * 20, StarSize.toPx() * 20),
                            colorFilter = ColorFilter.tint(signalDarkFun)
                        )
                    }
                }
            }
        }
    }
    LaunchedEffect(true) {
        timeAnimatable.animateTo(
            50f, animationSpec = tween(
                durationMillis = 6000
            )
        )
    }
}
