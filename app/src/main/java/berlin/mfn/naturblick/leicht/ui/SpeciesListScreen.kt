/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.data.Species

@Composable
fun SpeciesListScreen(species: List<Species>, onNavigateToSpeciesPortrait: (Species) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.padding(8.dp)
    ) {
        items(species) { s ->
            Column(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
                    .clickable { onNavigateToSpeciesPortrait(s) }
                    .padding(8.dp)
            ) {
                SpeciesImage(s, SpeciesImageType.AVATAR) {
                    if (s.isObserved) {
                        SeenBadge()
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(s.name)
            }
        }
    }
}