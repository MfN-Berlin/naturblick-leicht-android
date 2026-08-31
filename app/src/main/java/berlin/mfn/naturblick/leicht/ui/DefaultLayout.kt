/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.data.Copyright

@Composable
private fun LeftImage(image: Int, copyright: Copyright, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Image(
            painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .clip(MaterialTheme.shapes.medium)
                .aspectRatio(4f / 3f)
        )
        CopyrightText(copyright)
    }
}

@Composable
fun DefaultLayout(
    modifier: Modifier = Modifier,
    leftImage: Int,
    leftImageCopyright: Copyright,
    right: @Composable () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current
    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
        ) {
            LeftImage(leftImage, leftImageCopyright, modifier = Modifier.weight(1f, fill = false))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                right()
            }
        }
    } else {
        Column(
            modifier = modifier, verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
        ) {
            LeftImage(leftImage, leftImageCopyright)
            Column {
                right()
            }
        }
    }
}