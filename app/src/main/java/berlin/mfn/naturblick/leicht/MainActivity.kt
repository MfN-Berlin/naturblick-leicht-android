/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.SpeciesRepo
import berlin.mfn.naturblick.leicht.data.room.Db
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickLeichtTheme
import berlin.mfn.naturblick.leicht.util.AssetImage
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModelFactory


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Db.getDb(applicationContext)
        val repo = SpeciesRepo(db.speciesDao(), applicationContext)
        val viewModelFactory = SpeciesViewModelFactory(repo)

        enableEdgeToEdge()
        setContent {
            val viewModel: SpeciesViewModel = viewModel(factory = viewModelFactory)
            LaunchedEffect(Unit) {
                viewModel.loadSpecies()
            }
            val species by viewModel.species.collectAsState()

            NaturblickLeichtTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    Column {
                        SpeciesBatch(species, setObserved = viewModel::setObserved)
                    }
                }
            }
        }
    }
}

@Composable
fun SpeciesBatch(species: List<Species>, setObserved: (Int, Boolean) -> Unit) {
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
                    .clickable { setObserved(s.id, !s.isObserved) }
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

