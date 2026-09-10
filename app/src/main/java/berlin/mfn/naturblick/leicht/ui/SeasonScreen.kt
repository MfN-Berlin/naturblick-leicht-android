/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import berlin.mfn.naturblick.leicht.R

class Season(val iconId: Int, val name: String)

val seasons = listOf(
    Season(R.drawable.winter_24px, "Winter"),
    Season(R.drawable.spring_24px, "Frühling"),
    Season(R.drawable.sunny_24px, "Sommer"),
    Season(R.drawable.autumn_24px, "Herbst")
)

@Composable
fun SeasonScreen(modifier: Modifier = Modifier, toSpeciesList: () -> Unit) {

    var selectedIndex by remember { mutableIntStateOf(0) }

    SingleChoiceSegmentedButtonRow() {
        seasons.forEachIndexed { index, s ->
            SegmentedButton(
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = seasons.size
                ),
                onClick = { selectedIndex = index },
                selected = index == selectedIndex,
                label = {
                    Icon(
                        painter = painterResource(s.iconId),
                        contentDescription = null,
                        modifier = Modifier.size(ButtonDefaults.SmallIconSize),
                        tint = Color.Unspecified
                    )
                },
                colors = SegmentedButtonDefaults.colors(activeContentColor = Color.Black)
            )
        }
    }
}