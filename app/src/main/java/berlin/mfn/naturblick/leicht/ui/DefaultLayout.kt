/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import berlin.mfn.naturblick.leicht.data.SpeciesImage
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

@Composable
fun DefaultLayout(
    modifier: Modifier = Modifier,
    image: SpeciesImage,
    ttsModel: TTSViewModel,
    right: @Composable () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current
    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
        ) {
            ImageGallery(
                listOf(image),
                ttsModel,
                modifier = Modifier.weight(1f, fill = false)
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                right()
            }
        }
    } else {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
        ) {
            ImageGallery(listOf(image), ttsModel)
            Column {
                right()
            }
        }
    }
}
