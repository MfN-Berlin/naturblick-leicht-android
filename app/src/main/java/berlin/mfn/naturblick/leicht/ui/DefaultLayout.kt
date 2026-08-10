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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding

@Composable
fun DefaultLayout(
    orientation: Int,
    modifier: Modifier = Modifier,
    left: @Composable () -> Unit,
    right: @Composable () -> Unit
) {
    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(
            modifier = modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f, fill = false)
            ) {
                left()
            }
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                right()
            }
        }
    } else {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            left()
            Column {
                right()
            }
        }
    }
}