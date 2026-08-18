/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.doublePadding


@Composable
fun GridLayout(
    orientation: Int,
    modifier: Modifier,
    items: List<@Composable () -> Unit>
) {
    val rowSpace = if (orientation == ORIENTATION_LANDSCAPE) doublePadding else defaultPadding
    val itemsPerRow = if (orientation == ORIENTATION_LANDSCAPE) 4 else 3
    Column(
        verticalArrangement = Arrangement.spacedBy(defaultPadding),
        modifier = modifier
    ) {
        items.chunked(itemsPerRow).forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(rowSpace)) {
                rowItems.forEach { item ->
                    Box(
                        modifier = Modifier.weight(1f)
                    ) {
                        item()
                    }
                }

                repeat(itemsPerRow - rowItems.size) {
                    Spacer(
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}