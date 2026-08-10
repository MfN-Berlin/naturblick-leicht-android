/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.quadrupleEdgePadding
import berlin.mfn.naturblick.leicht.ui.theme.triplePadding
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

@Composable
fun FieldbookScreen(
    viewModel: FieldbookViewModel,
    species: List<Species>,
    ttsModel: TTSViewModel,
    onNavigateToFieldbookPortrait: (Observation) -> Unit
) {
    val observations by viewModel.observations.collectAsState(emptyList())
    val orientation = LocalConfiguration.current.orientation

    Column(
        modifier = Modifier
            .padding(horizontal = edgePadding, vertical = defaultPadding)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(defaultPadding),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(halfPadding)) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.fieldbook),
                    contentDescription = "",
                    tint = Color.Unspecified
                )
                Spacer(modifier = Modifier.width(8.dp))
                Headline(text = "Mein Natur-Buch", modifier = Modifier.weight(1f))
                TTSButton("Mein Natur-Buch", ttsModel)
            }

            BodyText(text = "Hier sind alle Tiere und Pflanzen, die du entdeckt hast")
        }
        if (observations.isNotEmpty()) {
            val scale = LocalConfiguration.current.fontScale
            if (orientation == ORIENTATION_LANDSCAPE) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        verticalArrangement = Arrangement.spacedBy(defaultPadding),
                        horizontalArrangement = Arrangement.spacedBy(triplePadding * (1 / (scale * scale))),
                        contentPadding = PaddingValues(
                            horizontal = quadrupleEdgePadding * (1 / (scale * scale)),
                            vertical = defaultPadding
                        )
                    ) {
                        gridContent(
                            observations,
                            species,
                            onNavigateToFieldbookPortrait
                        )
                    }
                }
            } else {
                Card(modifier = Modifier.fillMaxWidth()) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        verticalArrangement = Arrangement.spacedBy(defaultPadding),
                        horizontalArrangement = Arrangement.spacedBy(defaultPadding * (1 / scale)),
                        contentPadding = PaddingValues(
                            horizontal = edgePadding * (1 / scale),
                            vertical = defaultPadding
                        )
                    ) {
                        gridContent(
                            observations,
                            species,
                            onNavigateToFieldbookPortrait
                        )
                    }
                }
            }
        }
    }


}

fun LazyGridScope.gridContent(
    observations: List<Observation>,
    species: List<Species>,
    onNavigateToFieldbookPortrait: (Observation) -> Unit
) {
    item(span = {
        GridItemSpan(maxLineSpan)
    }) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            HeadlineSmall("Du hast bereits")
            Box(
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.star_filled),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(36.dp)
                )

                Text(
                    text = "" + observations.size,
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            HeadlineSmall(if (observations.size == 1) "Tier oder Pflanze entdeckt" else "Tiere und Pflanzen entdeckt")
        }
    }
    items(observations.size) { i ->
        species.find { it.id == observations[i].speciesId }?.let {
            SpeciesCard(it.copy(observedAt = null), light = true) {
                onNavigateToFieldbookPortrait(observations[i])
            }
        }
    }
}