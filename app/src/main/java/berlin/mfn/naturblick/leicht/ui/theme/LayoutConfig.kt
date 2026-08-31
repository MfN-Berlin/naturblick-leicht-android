/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui.theme

import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class LayoutConfig(val columns: Int, val defaultPadding: Dp, val edgePadding: Dp, val iconSize: Dp, val navTextSize: TextUnit) {
    val doublePadding = defaultPadding * 2
    val halfPadding = defaultPadding / 2
    val fieldbookAvatar = defaultPadding * 4

    companion object {
        val smallDevicesLayoutConfig = LayoutConfig(2, 16.dp, 24.dp, 36.dp, 18.sp)
        val mediumDevicesLayoutConfig = LayoutConfig(3, 24.dp, 30.dp, 40.dp, 20.sp)
        val bigDevicesLayoutConfig = LayoutConfig(4, 32.dp, 48.dp, 48.dp, 24.sp)

        fun fromWindowSizeClass(windowSizeClass: WindowSizeClass): LayoutConfig {
            return when (windowSizeClass.widthSizeClass) {
                WindowWidthSizeClass.Compact -> smallDevicesLayoutConfig
                WindowWidthSizeClass.Medium -> mediumDevicesLayoutConfig
                WindowWidthSizeClass.Expanded -> bigDevicesLayoutConfig
                else -> smallDevicesLayoutConfig
            }
        }
    }
}

val LocalLayoutConfig = compositionLocalOf { LayoutConfig.bigDevicesLayoutConfig }
