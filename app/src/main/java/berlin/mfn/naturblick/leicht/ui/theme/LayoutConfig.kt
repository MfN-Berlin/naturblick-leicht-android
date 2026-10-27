/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui.theme

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class LayoutConfig(
    val columns: Int,
    val defaultPadding: Dp,
    val edgePadding: Dp,
    val iconSize: Dp,
    val navTextSize: TextUnit,
    val moveSensitivity: Float
) {
    val doublePadding = defaultPadding * 2
    val halfPadding = defaultPadding / 2
    val fieldbookAvatar = defaultPadding * (8-columns)

    companion object {
        val smallDevicesLayoutConfig = LayoutConfig(2, 16.dp, 24.dp, 36.dp, 18.sp, 2f)
        val mediumDevicesLayoutConfig = LayoutConfig(3, 24.dp, 30.dp, 40.dp, 20.sp, 3f)
        val bigDevicesLayoutConfig = LayoutConfig(4, 32.dp, 48.dp, 48.dp, 24.sp, 3f)

        val smallDevicesPortraitLayoutConfig = LayoutConfig(2, 16.dp, 24.dp, 36.dp, 18.sp, 2f)
        val mediumDevicesPortraitLayoutConfig = LayoutConfig(3, 24.dp, 30.dp, 40.dp, 20.sp, 3f)
        val bigDevicesPortraitLayoutConfig = LayoutConfig(3, 32.dp, 48.dp, 48.dp, 24.sp, 3f)


        fun create(windowSizeClass: WindowSizeClass, orientation: Int): LayoutConfig {
            return if (orientation == ORIENTATION_LANDSCAPE) when (windowSizeClass.widthSizeClass) {
                WindowWidthSizeClass.Compact -> smallDevicesLayoutConfig
                WindowWidthSizeClass.Medium -> mediumDevicesLayoutConfig
                WindowWidthSizeClass.Expanded -> bigDevicesLayoutConfig
                else -> smallDevicesLayoutConfig
            } else when (windowSizeClass.widthSizeClass) {
                WindowWidthSizeClass.Compact -> smallDevicesPortraitLayoutConfig
                WindowWidthSizeClass.Medium -> mediumDevicesPortraitLayoutConfig
                WindowWidthSizeClass.Expanded -> bigDevicesPortraitLayoutConfig
                else -> smallDevicesPortraitLayoutConfig
            }
        }
    }
}

val LocalLayoutConfig = compositionLocalOf { LayoutConfig.bigDevicesLayoutConfig }
