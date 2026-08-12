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
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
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
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.ui.BodyText
import berlin.mfn.naturblick.leicht.ui.FieldbookPortraitScreen
import berlin.mfn.naturblick.leicht.ui.FieldbookScreen
import berlin.mfn.naturblick.leicht.ui.Headline
import berlin.mfn.naturblick.leicht.ui.IconButton
import berlin.mfn.naturblick.leicht.ui.SpeciesDiscoveredScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesListScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesPortraitScreen
import berlin.mfn.naturblick.leicht.ui.TTSButton
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickTheme
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconSize
import berlin.mfn.naturblick.leicht.ui.theme.logoSize
import berlin.mfn.naturblick.leicht.ui.theme.navTextSize
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
sealed interface NavDest {

    @Serializable
    data class SpeciesDiscovered(val speciesId: Int, val date: Long)

    @Serializable
    data class SpeciesPortrait(val speciesId: Int)

    @Serializable
    object SpeciesList

    @Serializable
    object Start

    @Serializable
    object Discover

    @Serializable
    data class FieldbookPortrait(val speciesId: Int)

    @Serializable
    object FieldBookList

    @Serializable
    object FieldBook
}

class MainActivity : ComponentActivity() {

    private val welcomeTitle = "Hallo Naturfreund.\nHallo Naturfreundin."
    private val welcomeText = buildAnnotatedString {
        append("Schön, dass du da bist.\n")
        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
            append("Entdecke ")
        }
        append("Tiere und Pflanzen in deiner Umgebung.\n\n")
        append("Wenn du ein Tier oder eine Pflanzen entdeckt hast,\n")
        append(" wird sie in ")
        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
            append("Mein Natur-Buch")
        }
        append(" gespeichert.\n\nViel Spaß.")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val scope = rememberCoroutineScope()
            val context = LocalContext.current
            val navController = rememberNavController()
            val fieldbookViewModel: FieldbookViewModel by viewModels()
            val speciesViewModel: SpeciesViewModel by viewModels()
            val ttsModel: TTSViewModel by viewModels()
            val species by speciesViewModel.allSpecies.collectAsState(emptyList())

            NaturblickTheme {
                Scaffold(
                    contentWindowInsets = WindowInsets.navigationBars,
                    bottomBar = {
                        MainBottomBar(navController, fieldbookViewModel)
                    }) { contentPadding ->

                    val modifier = Modifier
                        .background(MaterialTheme.colorScheme.background)
                        .padding(contentPadding)


                    NavHost(
                        navController = navController,
                        startDestination = NavDest.Start,
                        modifier = modifier
                    ) {
                        navigation<NavDest.Discover>(startDestination = NavDest.SpeciesList) {
                            composable<NavDest.SpeciesList> {
                                SpeciesListScreen(
                                    species,
                                    ttsModel,
                                    speciesViewModel
                                ) { selectedSpecies ->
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
                                    speciesViewModel,
                                    ttsModel,
                                    onSpeciesDiscovered = { discoveredSpecies ->
                                        val observation = Observation(discoveredSpecies.id)
                                        scope.launch {
                                            FieldbookDb.db(context).fieldbook().insertObservation(
                                                observation
                                            )
                                        }
                                        navController.navigate(
                                            route = NavDest.SpeciesDiscovered(
                                                discoveredSpecies.id,
                                                observation.date.toEpochDays()
                                            )
                                        )
                                    }
                                ) {
                                    navController.navigateUp()
                                }
                            }
                            composable<NavDest.SpeciesDiscovered> { backStackEntry ->
                                val discovered: NavDest.SpeciesDiscovered =
                                    backStackEntry.toRoute()
                                SpeciesDiscoveredScreen(
                                    speciesId = discovered.speciesId,
                                    date = LocalDate.fromEpochDays(discovered.date),
                                    speciesViewModel,
                                    ttsModel,
                                    onReturn = {
                                        navController.popBackStack(NavDest.SpeciesList, false)
                                    }
                                ) {
                                    scope.launch {
                                        FieldbookDb.db(context).fieldbook().deleteObservation(
                                            discovered.speciesId
                                        )
                                    }
                                    navController.navigateUp()
                                }
                            }
                        }
                        composable<NavDest.Start> {
                            Splashscreen(
                                ttsModel,
                                toEntd = { navController.navigate(NavDest.SpeciesList) })
                        }
                        navigation<NavDest.FieldBook>(startDestination = NavDest.FieldBookList) {
                            composable<NavDest.FieldBookList> {
                                LaunchedEffect(Unit) {
                                    FieldbookDb.db(context).fieldbook().markAllSeen()
                                }
                                FieldbookScreen(
                                    fieldbookViewModel,
                                    species,
                                    ttsModel,
                                    onNavigateToFieldbookPortrait = { o ->
                                        navController.navigate(NavDest.FieldbookPortrait(o.speciesId))
                                    },
                                    onNavigateToSpeciesList = { navController.navigate(NavDest.SpeciesList) }
                                )
                            }
                            composable<NavDest.FieldbookPortrait> { backStackEntry ->
                                val speciesId: Int =
                                    backStackEntry.toRoute<NavDest.FieldbookPortrait>().speciesId
                                FieldbookPortraitScreen(
                                    fieldbookViewModel,
                                    speciesViewModel,
                                    ttsModel = ttsModel,
                                    speciesId,
                                    onUndo = {
                                        scope.launch {
                                            FieldbookDb.db(context).fieldbook().deleteObservation(
                                                speciesId
                                            )
                                        }
                                        navController.navigateUp()
                                    },
                                    onReturn = {
                                        navController.navigateUp()
                                    })
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun Splashscreen(ttsModel: TTSViewModel, toEntd: () -> Unit) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Box {
                Image(
                    painter = painterResource(id = R.drawable.splash_img),
                    contentDescription = "splash image",
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = edgePadding)
                        .statusBarsPadding()
                        .padding(top = defaultPadding)
                        .align(Alignment.TopCenter)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_museum_logo),
                        contentDescription = null,
                        modifier = Modifier
                            .height(logoSize)
                    )
                    TTSButton(welcomeTitle + "\n" + welcomeText, ttsModel)
                }
            }

            Column(
                modifier = Modifier
                    .padding(
                        start = edgePadding,
                        top = edgePadding,
                        end = edgePadding,
                        bottom = halfPadding
                    ),
                verticalArrangement = Arrangement.spacedBy(halfPadding)

            ) {
                Headline("Schön, dass du da bist.")
                BodyText(text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(fontWeight = FontWeight.Black)
                    ) {
                        append("Entdecke ")
                    }
                    append("Tiere und Pflanzen in deiner Umgebung.\nWenn du ein Tier oder eine Pflanze entdeckt hast,\n wird sie in ")
                    withStyle(
                        style = SpanStyle(fontWeight = FontWeight.Black)
                    ) {
                        append("Mein Natur-Buch ")
                    }
                    append("gespeichert.")
                })
                IconButton(
                    "Gehe auf Entdeckungstour",
                    R.drawable.bird24,
                    onClick = toEntd,
                    colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
                )
            }

        }
    }

    @Composable
    private fun MainBottomBar(
        navHostController: NavHostController,
        fieldbookViewModel: FieldbookViewModel
    ) {
        val currentDestination by navHostController.currentBackStackEntryAsState()
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .padding(vertical = halfPadding, horizontal = halfPadding)
        ) {
            NavigationBar {
                NavigationBarItem(
                    icon = {
                        Icon(
                            painterResource(R.drawable.home),
                            contentDescription = "Start",
                            modifier = Modifier.size(iconSize)
                        )
                    },
                    label = { Text("Start", fontSize = navTextSize) },
                    selected = currentDestination?.destination?.hierarchy?.any {
                        it.hasRoute(NavDest.Start::class)
                    } ?: false,
                    onClick = {
                        navHostController.navigate(NavDest.Start)
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            painterResource(R.drawable.discover),
                            contentDescription = "Entdecken",
                            modifier = Modifier.size(iconSize)
                        )
                    },
                    label = { Text("Entdecken", fontSize = navTextSize) },
                    selected = currentDestination?.destination?.hierarchy?.any {
                        it.hasRoute(NavDest.Discover::class)
                    } ?: false,
                    onClick = {
                        navHostController.navigate(NavDest.Discover)
                    }
                )
                NavigationBarItem(
                    icon = {
                        BadgedBox(badge = {
                            val newItems by fieldbookViewModel.numNewItems.collectAsState(0)
                            if (newItems > 0) {
                                Icon(
                                    painter = painterResource(R.drawable.star_filled),
                                    contentDescription = null,
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }) {
                            Icon(
                                painterResource(R.drawable.fieldbook),
                                contentDescription = "Mein Natur-Buch",
                                modifier = Modifier.size(iconSize)
                            )
                        }
                    },
                    label = {
                        Text(
                            "Mein Natur-Buch",
                            textAlign = TextAlign.Center,
                            fontSize = navTextSize
                        )
                    },
                    selected = currentDestination?.destination?.hierarchy?.any {
                        it.hasRoute(NavDest.FieldBook::class)
                    } ?: false,
                    onClick = {
                        navHostController.navigate(NavDest.FieldBook)
                    }
                )
            }
        }
    }
}