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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import androidx.navigation.toRoute
import berlin.mfn.naturblick.leicht.ui.Fieldbook
import berlin.mfn.naturblick.leicht.ui.SpeciesListScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesPortraitScreen
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickNavigationBarDefaults
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickTheme
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavDest {

    @Serializable
    object Splashscreen

    @Serializable
    data class SpeciesPortrait(val speciesId: Int)

    @Serializable
    object SpeciesList

    @Serializable
    object Start

    @Serializable
    object Discover

    @Serializable
    object FieldBook
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val fieldbookViewModel: FieldbookViewModel by viewModels()
            val viewModel: SpeciesViewModel by viewModels()
            val species by viewModel.allSpecies.collectAsState(emptyList())
            NaturblickTheme {
                Scaffold(
                    bottomBar = {
                        MainBottomBar(navController)
                    }) { contentPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = NavDest.Start,
                        modifier = Modifier.padding(contentPadding)
                    ) {
                        navigation<NavDest.Discover>(startDestination = NavDest.SpeciesList) {
                            composable<NavDest.SpeciesList> {
                                SpeciesListScreen(species) { selectedSpecies ->
                                    navController.navigate(
                                        route = NavDest.SpeciesPortrait(
                                            selectedSpecies.id
                                        )
                                    )
                                }
                            }
                            composable<NavDest.SpeciesPortrait> { backStackEntry ->
                                val speciesPortrait: NavDest.SpeciesPortrait =
                                    backStackEntry.toRoute()
                                SpeciesPortraitScreen(
                                    speciesId = speciesPortrait.speciesId,
                                    viewModel
                                )
                            }
                        }
                        composable<NavDest.Start> {
                            Splashscreen {
                                navController.navigate(
                                    route = NavDest.SpeciesList
                                )
                            }
                        }
                        composable<NavDest.FieldBook> {
                            Fieldbook(fieldbookViewModel, species)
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
                text = "Mit dieser App kannst du die Natur entdecken.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onOk
            ) {
                Text("Jetzt starten")
            }
        }
    }

    @Composable
    private fun MainBottomBar(
        navHostController: NavHostController
    ) {
        val currentDestination by navHostController.currentBackStackEntryAsState()
        NavigationBar {
            NavigationBarItem(
                selected = currentDestination?.destination?.hierarchy?.any {
                    it.hasRoute(NavDest.Start::class)
                } ?: false,
                icon = {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = "Home"
                    )
                },
                onClick = {
                    navHostController.navigate(NavDest.Start)
                },
                label = { Text("Start") },
                colors = NaturblickNavigationBarDefaults.itemColors()

            )
            NavigationBarItem(
                selected = currentDestination?.destination?.hierarchy?.any {
                    it.hasRoute(NavDest.Discover::class)
                } ?: false,
                icon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Discover"
                    )
                },
                onClick = {
                    navHostController.navigate(NavDest.Discover)
                },
                label = { Text("Entdecken") },
                colors = NaturblickNavigationBarDefaults.itemColors()
            )
            NavigationBarItem(
                selected = currentDestination?.destination?.hierarchy?.any {
                    it.hasRoute(NavDest.FieldBook::class)
                } ?: false,
                icon = {
                    Icon(
                        Icons.Default.ShoppingCart,
                        contentDescription = "Fieldbook"
                    )
                },
                onClick = {
                    navHostController.navigate(NavDest.FieldBook)
                },
                label = { Text("Mein Natur-Buch") },
                colors = NaturblickNavigationBarDefaults.itemColors()
            )
        }
    }
}