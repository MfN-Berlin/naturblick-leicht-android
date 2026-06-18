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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.AppScaffold
import berlin.mfn.naturblick.leicht.ui.SpeciesListScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesPortraitScreen
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickTheme
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import kotlinx.serialization.Serializable

sealed interface NavDest {

    @Serializable
    object Splashscreen

    @Serializable
    data class SpeciesPortrait(val speciesId: Int)

    @Serializable
    object SpeciesList
}


class MainActivity : ComponentActivity() {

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
                    NavHost(navController = navController, startDestination = NavDest.Splashscreen) {
                        composable<NavDest.Splashscreen> {
                            AppScaffold(navController, title = "") {
                                Splashscreen {
                                    navController.navigate(NavDest.SpeciesList) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            inclusive = true
                                        }
                                    }
                                }
                            }
                        }
                        composable<NavDest.SpeciesList> {
                            AppScaffold(navController, bottomBar = {
                                MainBottomBar(levels, viewModel::setSelectedLevel, selectedLevel)
                            }) {
                                SpeciesListScreen(species) { selectedSpecies ->
                                    navController.navigate(
                                        route = NavDest.SpeciesPortrait(
                                            selectedSpecies.id
                                        )
                                    )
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
                                    PortraitBottomBar(navController, viewModel::toggleObserved, speciesPortrait, selectedSpecies)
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

    @Composable
    private fun Splashscreen(onOk: () -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Willkommen bei Naturblick",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Diese App begleitet dich die Natur zu erkunden.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onOk
            ) {
                Text("Jetzt loslegen")
            }
        }
    }

    @Composable
    private fun MainBottomBar(
        levels: List<Int>,
        setSelectedLevel: (Int) -> Unit,
        selectedLevel: Int
    ) {
        BottomAppBar {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .padding(16.dp)
            ) {
                levels.forEach { level ->
                    IconButton(
                        onClick = { setSelectedLevel(level) },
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
    }

    @Composable
    private fun PortraitBottomBar(
        navController: NavHostController,
        toggleObserved: (Int) -> Unit,
        speciesPortrait: NavDest.SpeciesPortrait,
        selectedSpecies: Species
    ) {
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
                        toggleObserved(speciesPortrait.speciesId)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (selectedSpecies.isObserved) "Nicht gesehen" else "Gesehen")
                }
            }
        }
    }
}