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
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import berlin.mfn.naturblick.leicht.ui.SpeciesListScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesPortraitScreen
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickTheme
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import kotlinx.serialization.Serializable

sealed interface NavDest {
    @Serializable
    data class SpeciesPortrait(val speciesId: Int)

    @Serializable
    object SpeciesList
}


class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun AppScaffold(
        navController: NavController,
        title: String = "Naturblick Leicht",
        bottomBar: @Composable (() -> Unit) = {},
        content: @Composable (PaddingValues) -> Unit,
    ) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = if (navController.previousBackStackEntry != null) {
                        {
                            IconButton(onClick = { navController.navigateUp() }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Zurück"
                                )
                            }
                        }
                    } else {
                        {}
                    }
                )
            },
            content = { contentPadding ->
                Column(modifier = Modifier.padding(contentPadding)) {
                    content(contentPadding)
                }
            },
            bottomBar = bottomBar
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val viewModel: SpeciesViewModel by viewModels()
            val species by viewModel.speciesForSelectedLevel.collectAsState(emptyList())
            val levels by viewModel.levels.collectAsState(emptyList())
            val selectedLevel by viewModel.selectedLevel.collectAsState(1)

            NaturblickTheme {
                Surface {
                    NavHost(navController = navController, startDestination = NavDest.SpeciesList) {
                        composable<NavDest.SpeciesList> {
                            AppScaffold(navController, bottomBar = {
                                BottomAppBar {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        modifier = Modifier
                                            .padding(16.dp)
                                    ) {
                                        levels.forEach { level ->
                                            IconButton(
                                                onClick = { viewModel.setSelectedLevel(level) },
                                                modifier = Modifier
                                                    .size(48.dp)
                                                    .background(
                                                        color = if (level == selectedLevel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                                                        shape = CircleShape
                                                    )
                                            ) {
                                                Text(
                                                    text = level.toString(),
                                                    color = if (level == selectedLevel) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }
                            }) {
                                Column {
                                    SpeciesListScreen(species) { selectedSpecies ->
                                        navController.navigate(
                                            route = NavDest.SpeciesPortrait(
                                                selectedSpecies.id
                                            )
                                        )
                                    }
                                }
                            }
                        }
                        composable<NavDest.SpeciesPortrait> { backStackEntry ->
                            val speciesPortrait: NavDest.SpeciesPortrait = backStackEntry.toRoute()
                            val selectedSpecies =
                                species.first { it.id == speciesPortrait.speciesId }
                            AppScaffold(
                                navController,
                                title = selectedSpecies.name,
                                bottomBar = {
                                    BottomAppBar {
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            FilledTonalButton(
                                                { navController.navigateUp() },
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text("Zurück")
                                            }
                                            Button(
                                                {
                                                    viewModel.toggleObserved(speciesPortrait.speciesId)
                                                },
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Text(if (species.first {
                                                        it.id == speciesPortrait.speciesId
                                                    }.isObserved) "Nicht gesehen" else "Gesehen")
                                            }
                                        }
                                    }
                                }) {
                                SpeciesPortraitScreen(
                                    speciesId = speciesPortrait.speciesId,
                                    viewModel
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}