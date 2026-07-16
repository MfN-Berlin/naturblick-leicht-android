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
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.black
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.quarterPadding
import berlin.mfn.naturblick.leicht.ui.theme.summerColor
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val summerText = buildString {
    append("Jetzt ist Sommer.\n")
    append("Hier sind Tiere und Pflanzen, die du im Sommer entdecken kannst.\n")
    append("Tippe auf ein Bild für mehr Infos.")
}

@Composable
fun SpeciesCard(s: Species, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val animatedAlpha by animateFloatAsState(
        targetValue = if (s.isObserved) 0f else 1f,
        animationSpec = tween(5000,0)
    )
    Box {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0x22444444)),
            modifier = Modifier.graphicsLayer {
            alpha = 1.0f - animatedAlpha
        }.aspectRatio(6f / 5f)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize()) {
                Icon(
                    painter = painterResource(R.drawable.smile),
                    tint = Color(0x22444444),
                    contentDescription = ""
                )
                Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
                Text("Entdeckt", color = Color(0x22444444))
            }
        }
        Card(
        onClick = if (s.isObserved) ({}) else onClick,
        modifier = Modifier.graphicsLayer {
            alpha = animatedAlpha
        }.aspectRatio(6f / 5f)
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
                TextContent()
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