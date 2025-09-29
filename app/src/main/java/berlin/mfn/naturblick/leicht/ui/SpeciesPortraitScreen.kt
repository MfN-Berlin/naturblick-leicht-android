/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
    species?.let {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            SpeciesImage(it)
            Button(onClick = { viewModel.toggleObserved(it.id) }) {
                Text(if (it.isObserved) "Doch nicht gesehen" else "Gesehen")
            }
        }
    }
}
