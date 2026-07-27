/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import berlin.mfn.naturblick.leicht.ui.theme.quarterPadding
import berlin.mfn.naturblick.leicht.ui.theme.summerColor
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val summerText = buildString {
    append("Hier sind Tiere und Pflanzen, die du im Sommer entdecken kannst.\n")
}

val summerSeasonText = "Sommer"

val counterText = "von 8 entdeckt"

@Composable
fun SpeciesCard(s: Species, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val animatedAlpha by animateFloatAsState(
        targetValue = if (s.isObserved) 0f else 1f,
        animationSpec = tween(2000, 0)
    )
    Card(
        onClick = if (s.isObserved) ({}) else onClick,
        modifier = Modifier
            .graphicsLayer {
                alpha = animatedAlpha
            }
            .aspectRatio(6f / 5f)
    ) {
        Box(contentAlignment = Alignment.BottomStart) {
            Image(
                painterResource(s.image),
                contentDescription = s.name,
                contentScale = ContentScale.Crop,
                modifier = modifier.fillMaxWidth()
            )
            Text(
                s.name,
                color = black,
                modifier = Modifier
                    .background(white)
                    .padding(horizontal = quarterPadding, vertical = quarterPadding)
                    .fillMaxWidth()
            )
        }
    }
}


@Composable
fun SpeciesColumn(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(edgePadding),
        modifier = modifier
    ) {
        content()
    }
}

@Composable
fun SpeciesRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(defaultPadding),
        modifier = modifier
    ) {
        content()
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
        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .background(summerColor)
                .padding(vertical = defaultPadding, horizontal = edgePadding)
                .fillMaxSize()
        ) {
            Column(modifier = Modifier.width(IntrinsicSize.Max)) {
                Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                    TTSButton(summerText, ttsModel)
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(defaultPadding),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        modifier = Modifier.size(90.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.sunny_24px),
                                contentDescription = "",
                                modifier = Modifier.size(ButtonDefaults.LargeIconSize),
                                tint = Color.Unspecified
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                summerSeasonText,
                                color = Color.Black,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    Column {
                        TextContent()
                        Counter(viewModel)
                    }
                }

                if (orientation == ORIENTATION_LANDSCAPE) {
                    SpeciesListScreenLandscape(species, onNavigateToSpeciesPortrait)
                } else {
                    SpeciesListScreenPortrait(species, onNavigateToSpeciesPortrait)
                }
            }
        }
    }
}

@Composable
fun Counter(viewModel: SpeciesViewModel) {
    val count by viewModel.obsCount.collectAsState(0)

    Row {
        repeat(count) {
            Icon(
                painter = painterResource(R.drawable.circle_filled_24px),
                contentDescription = "circle filled",
                tint = Color.Unspecified
            )
        }
        repeat(8 - count) {
            Icon(
                painter = painterResource(R.drawable.circle_24px),
                contentDescription = "circle",
                tint = Color.Unspecified
            )
        }
        Text(
            text = "$count",
            style = MaterialTheme.typography.bodyMediumEmphasized,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = counterText,
            style = MaterialTheme.typography.bodyMediumEmphasized,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun TextContent() {
    Text(
        text = "Entdecken",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start
    )
    Text(
        text = summerText,
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Start
    )
}

@Composable
fun SpeciesListScreenLandscape(
    species: List<Species>,
    onNavigateToSpeciesPortrait: (Species) -> Unit
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(defaultPadding),
        modifier = Modifier.padding(top = defaultPadding)
    ) {
        SpeciesRow(modifier = Modifier.weight(1f)) {
            SpeciesCard(species[0], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[0])
            }
            SpeciesCard(species[1], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[1])
            }
            SpeciesCard(species[2], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[2])
            }
            SpeciesCard(species[3], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[3])
            }
        }
        SpeciesRow(modifier = Modifier.weight(1f)) {
            SpeciesCard(species[4], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[4])
            }
            SpeciesCard(species[5], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[5])
            }
            SpeciesCard(species[6], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[6])
            }
            SpeciesCard(species[7], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[7])
            }
        }
    }
}

@Composable
fun SpeciesListScreenPortrait(
    species: List<Species>,
    onNavigateToSpeciesPortrait: (Species) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(defaultPadding),
        modifier = Modifier.padding(top = defaultPadding)
    ) {
        SpeciesColumn(modifier = Modifier.weight(1f)) {
            SpeciesCard(species[0], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[0])
            }
            SpeciesCard(species[3], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[3])
            }
            SpeciesCard(species[6], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[6])
            }
        }
        SpeciesColumn(modifier = Modifier.weight(1f)) {
            SpeciesCard(species[1], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[1])
            }
            SpeciesCard(species[4], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[4])
            }
            SpeciesCard(species[7], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[7])
            }
        }
        SpeciesColumn(modifier = Modifier.weight(1f)) {
            SpeciesCard(species[2], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[2])
            }
            SpeciesCard(species[5], modifier = Modifier.weight(1f)) {
                onNavigateToSpeciesPortrait(species[5])
            }
        }
    }
}