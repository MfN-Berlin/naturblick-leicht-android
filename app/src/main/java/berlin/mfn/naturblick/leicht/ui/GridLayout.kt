/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.indication
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.doublePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconSize
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel


@Composable
fun DefaultHeaderLayout(
    iconId: Int,
    ttsModel: TTSViewModel,
    tts: String,
    title: String,
    subtitle: String? = null,
    iconTint: Color = white
) {
    Column(verticalArrangement = Arrangement.spacedBy(halfPadding)) {
        FlowRow(
            horizontalArrangement = Arrangement.SpaceBetween,
            itemVerticalAlignment = Alignment.Bottom,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(halfPadding),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(
                        iconId
                    ),
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(iconSize)
                )
                Headline(text = title)
            }
            TTSButton(tts, ttsModel)
        }
        subtitle?.let {
            BodyText(text = it)
        }
    }
}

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