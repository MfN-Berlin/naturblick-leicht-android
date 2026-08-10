/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel

@Composable
fun Fieldbook(viewModel: FieldbookViewModel, species: List<Species>, onObservationClick: (Observation) -> Unit) {
    val observations by viewModel.observations.collectAsState(emptyList())
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        observations.forEach { o ->
            Row {
                Button(onClick = {
                    onObservationClick(o)
                }) {
                    Text("${ species.find { it.id == o.speciesId }?.name} ${o.date}")
                }
            }
        }
    }
}