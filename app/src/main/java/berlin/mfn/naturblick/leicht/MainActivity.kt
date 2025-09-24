/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickLeichtTheme
import berlin.mfn.naturblick.leicht.util.AssetImage
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel


class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: SpeciesViewModel by viewModels()
            val species by viewModel.species.collectAsState(emptyList())
            var selectedSpeciesId by remember { mutableStateOf<Int?>(null) }
            val selectedSpecies = species.firstOrNull { it.id == selectedSpeciesId }

            NaturblickLeichtTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = selectedSpecies?.name ?: "Naturblick Leicht"
                                )
                            },
                            navigationIcon = {
                                if (selectedSpecies != null) {
                                    IconButton(onClick = { selectedSpeciesId = null }) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                            contentDescription = "Zurück"
                                        )
                                    }
                                }
                            }
                        )
                    }
                ) { contentPadding ->
                    Column(modifier = Modifier.padding(contentPadding)) {
                        if (selectedSpeciesId == null) {
                            SpeciesBatch(species) { s ->
                                selectedSpeciesId = s.id
                            }
                        } else {
                            Portrait(
                                species = selectedSpecies!!,
                                toggleObserved = { viewModel.toggleObserved(selectedSpecies.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Portrait(species: Species, toggleObserved: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        SpeciesImage(species)
        Button(onClick = toggleObserved) {
            Text(if (species.isObserved) "Doch nicht gesehen" else "Gesehen")
        }
    }
}

@Composable
fun SpeciesImage(species: Species) {
    Box(
        modifier = Modifier,
        contentAlignment = Alignment.Center
    ) {
        AssetImage(
            species.imageUrl.substring(species.imageUrl.lastIndexOf("/") + 1)
        )

        if (species.isObserved) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Gesehen",
                tint = Color.Green,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(4.dp)
            )
        }
    }
}

@Composable
fun SpeciesBatch(species: List<Species>, selectSpecies: (Species) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.padding(8.dp)
    ) {
        items(species) { s ->
            Column(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
                    .border(
                        width = if (s.isObserved) 2.dp else 0.dp,
                        color = if (s.isObserved) Color.Green else Color.Transparent,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable { selectSpecies(s) }
                    .padding(8.dp)
            ) {
                //TODO: remove substring if imageUrl served correctly by django
                AssetImage(s.imageUrl.substring(s.imageUrl.lastIndexOf("/") + 1))
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = s.name
                )
            }
        }
    }
}

