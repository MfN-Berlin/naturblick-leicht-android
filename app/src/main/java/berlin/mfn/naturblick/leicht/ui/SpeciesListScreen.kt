/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.black
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.quadrupleEdgePadding
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun
import berlin.mfn.naturblick.leicht.ui.theme.triplePadding
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val summerText = buildString {
    append("Hier sind Tiere und Pflanzen, die du im Sommer entdecken kannst.")
}

val counterText = "von 8 entdeckt"

@Composable
fun SpeciesCard(s: Species, light: Boolean = false, onClick: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(halfPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(!s.isObserved, onClick = onClick)
    ) {
        if(!s.isObserved) {
            Image(
                painterResource(s.image),
                contentDescription = s.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .aspectRatio(1f)
                    .clip(CircleShape)
                    .fillMaxWidth()
            )
        } else {
            Image(
                painterResource(R.drawable.star_filled),
                contentDescription = s.name,
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxWidth()
            )
        }
        Text(
            s.name,
            color = if (light) black else
                if(s.isObserved) signalDarkFun else white,
            style = MaterialTheme.typography.titleMedium
        )
    }
}
@Composable
fun Counter(viewModel: SpeciesViewModel) {
    val count by viewModel.obsCount.collectAsState(0)

    Row(verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        repeat(count) {
            Icon(
                painter = painterResource(R.drawable.star_small),
                contentDescription = "star filled",
                tint = Color.Unspecified
            )
        }
        repeat(8 - count) {
            Icon(
                painter = painterResource(R.drawable.star),
                contentDescription = "star",
                tint = Color.Unspecified
            )
        }
        Text(
            text = "$count",
            style = MaterialTheme.typography.bodyMediumEmphasized,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = counterText,
            style = MaterialTheme.typography.bodyMediumEmphasized,
            fontWeight = FontWeight.Bold
        )
    }
}

fun LazyGridScope.gridContent(species: List<Species>, ttsModel: TTSViewModel, viewModel: SpeciesViewModel, onNavigateToSpeciesPortrait: (Species) -> Unit) {
    item(span = {
        GridItemSpan(maxLineSpan)
    }) {
        Column(verticalArrangement = Arrangement.spacedBy(halfPadding)) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.bird24),
                    contentDescription = "",
                    tint = Color.Unspecified
                )
                Spacer(modifier = Modifier.width(8.dp))
                Headline(text = "Entdecken", modifier = Modifier.weight(1f))
                TTSButton(summerText, ttsModel)
            }

            BodyText(text = summerText)
            Counter(viewModel)
        }
    }
    items(species.size) { i ->
        SpeciesCard(species[i]) {
            onNavigateToSpeciesPortrait(species[i])
        }
    }
}

@Composable
fun SpeciesListScreen(
    species: List<Species>,
    ttsModel: TTSViewModel,
    viewModel: SpeciesViewModel,
    onNavigateToSpeciesPortrait: (Species) -> Unit
) {
    val orientation = LocalConfiguration.current.orientation

    if (species.isNotEmpty()) {
        val scale = LocalConfiguration.current.fontScale
        if(orientation == ORIENTATION_LANDSCAPE) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                verticalArrangement = Arrangement.spacedBy(defaultPadding),
                horizontalArrangement = Arrangement.spacedBy(triplePadding * (1 / (scale * scale))),
                contentPadding = PaddingValues(
                    horizontal = quadrupleEdgePadding * (1 / (scale * scale)),
                    vertical = defaultPadding
                )
            ) {
                gridContent(species, ttsModel, viewModel, onNavigateToSpeciesPortrait)
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(defaultPadding),
                horizontalArrangement = Arrangement.spacedBy(defaultPadding * (1 / scale)),
                contentPadding = PaddingValues(
                    horizontal = edgePadding * (1 / scale),
                    vertical = defaultPadding
                )
            ) {
                gridContent(species, ttsModel, viewModel, onNavigateToSpeciesPortrait)
            }
        }
    }
}
