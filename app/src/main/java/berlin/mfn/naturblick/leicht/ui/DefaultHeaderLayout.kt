/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.flowRowVerticalPadding
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

@Composable
fun DefaultHeaderLayout(
    iconId: Int?,
    ttsModel: TTSViewModel,
    tts: String,
    title: String,
    subtitle: AnnotatedString? = null,
    iconTint: Color = white
) {
    val layoutConfig = LocalLayoutConfig.current
    Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)) {
        FlowRow(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(flowRowVerticalPadding),
            itemVerticalAlignment = Alignment.Bottom,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (iconId != null) {
                    Icon(
                        painter = painterResource(
                            iconId
                        ),
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(layoutConfig.iconSize)
                    )
                }
                Headline(text = title, modifier = Modifier.semantics {
                    hideFromAccessibility()
                })
            }
            TTSButton(tts, ttsModel)
        }
        subtitle?.let {
            BodyText(text = it)
        }
    }
}