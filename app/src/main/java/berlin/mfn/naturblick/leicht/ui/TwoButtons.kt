/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.gray

@Composable
fun TwoButtons(
    text1: String,
    icon1: Int,
    onClick1: () -> Unit,
    text2: String,
    icon2: Int,
    onClick2: () -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current
    FlowRow(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
        modifier = Modifier.fillMaxWidth()
    ) {
        IconButton(
            text = text1,
            resourceId = icon1,
            onClick = onClick1,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
        IconButton(
            text = text2,
            resourceId = icon2,
            onClick = onClick2,
            colors = ButtonDefaults.buttonColors(containerColor = gray)
        )
    }
}