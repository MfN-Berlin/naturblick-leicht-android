/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel

@Composable
fun SpeciesPortraitScreen(speciesId: Int, viewModel: SpeciesViewModel) {
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    species?.let { species ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            SpeciesImage(species, SpeciesImageType.AVATAR)
            SpeciesSound(species)
            species.recognize.split("#").forEach {
                Text(it)
            }
            SpeciesImage(species, SpeciesImageType.RECOGNIZE)
            species.goodToKnow.split("#").forEach {
                Text(it)
            }
            SpeciesImage(species, SpeciesImageType.GOODTOKNOW)
        }
    }
}
