/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.black
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.quarterPadding
import berlin.mfn.naturblick.leicht.ui.theme.signalPeace
import berlin.mfn.naturblick.leicht.ui.theme.springGradient
import berlin.mfn.naturblick.leicht.ui.theme.white

@Composable
fun SpeciesCard(s: Species, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.aspectRatio(6f / 5f)
    ) {
        Box(contentAlignment = Alignment.BottomStart) {
            Image(
                painterResource(s.image),
                contentDescription = s.name,
                contentScale = ContentScale.Crop,
                modifier = modifier.fillMaxWidth()
            )
            if(s.isObserved) {
                Box(
                    modifier = Modifier.align(Alignment.TopEnd).padding(halfPadding).wrapContentSize()) {
                    Icon(
                        painter = painterResource(R.drawable.seen),
                        tint = white,
                        contentDescription = "Gesehen",
                        modifier = Modifier.size(edgePadding)
                    )
                    Icon(
                        painter = painterResource(R.drawable.seen_check),
                        tint = signalPeace,
                        contentDescription = "",
                        modifier = Modifier.size(edgePadding)
                    )
                }
            }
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
                            onNavigateToSpeciesPortrait: (Species) -> Unit) {
        val orientation = LocalConfiguration.current.orientation

    if(species.isNotEmpty()) {
        if (orientation == ORIENTATION_LANDSCAPE) {
            SpeciesListScreenLandscape(species, onNavigateToSpeciesPortrait)
        } else {
            SpeciesListScreenPortrait(species, onNavigateToSpeciesPortrait)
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
        text = buildString {
            append("Jetzt ist Sommer.\n")
            append("Hier sind Tiere und Pflanzen, die du im Sommer entdecken kannst.\n")
            append("Tippe auf ein Bild für mehr Infos.")
        },
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Start
    )
}

@Composable
fun SpeciesListScreenLandscape(
    species: List<Species>,
    onNavigateToSpeciesPortrait: (Species) -> Unit
) {
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .background(springGradient)
            .padding(defaultPadding)
            .fillMaxSize()
    ) {
        Column {
            TextContent()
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
                    SpeciesCard(species[4], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[4])
                    }
                    SpeciesCard(species[5], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[5])
                    }
                }
            }
        }
    }
}

@Composable
fun SpeciesListScreenPortrait(
    species: List<Species>,
    onNavigateToSpeciesPortrait: (Species) -> Unit
) {
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .background(springGradient)
            .padding(defaultPadding)
            .fillMaxSize()
    ) {
        Column {
            TextContent()
            Row(
                horizontalArrangement = Arrangement.spacedBy(defaultPadding),
                modifier = Modifier.padding(top = defaultPadding)
            ) {
                SpeciesColumn(modifier = Modifier.weight(1f)) {
                    SpeciesCard(species[0], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[0])
                    }
                    SpeciesCard(species[1], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[1])
                    }
                    SpeciesCard(species[2], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[2])
                    }
                }
                SpeciesColumn(modifier = Modifier.weight(1f)) {
                    SpeciesCard(species[3], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[3])
                    }
                    SpeciesCard(species[4], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[4])
                    }
                    SpeciesCard(species[5], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[5])
                    }
                }
                SpeciesColumn(modifier = Modifier.weight(1f)) {
                    SpeciesCard(species[4], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[4])
                    }
                    SpeciesCard(species[5], modifier = Modifier.weight(1f)) {
                        onNavigateToSpeciesPortrait(species[5])
                    }
                }
            }
        }
    }
}