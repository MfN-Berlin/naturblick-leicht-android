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
import androidx.annotation.Keep
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import androidx.navigation.toRoute
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.ui.AboutScreen
import berlin.mfn.naturblick.leicht.ui.FeedbackScreen
import berlin.mfn.naturblick.leicht.ui.AccessibilityScreen
import berlin.mfn.naturblick.leicht.ui.DensityScaledContent
import berlin.mfn.naturblick.leicht.ui.FieldbookPortraitScreen
import berlin.mfn.naturblick.leicht.ui.FieldbookScreen
import berlin.mfn.naturblick.leicht.ui.ImprintScreen
import berlin.mfn.naturblick.leicht.ui.PrivacyScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesDiscoveredScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesListScreen
import berlin.mfn.naturblick.leicht.ui.SpeciesPortraitScreen
import berlin.mfn.naturblick.leicht.ui.SplashScreen
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.NaturblickTheme
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.time.Month

const val fieldbookNavTitle = "Natur-Buch"
const val speciesListNavTitle = "Entdecken"
const val startNavTitle = "Start"

@Keep
@Serializable
enum class Season(val gername: String, val iconId: Int) {
    WINTER("Winter", R.drawable.winter_24px),
    SPRING("Frühling", R.drawable.spring_24px),
    SUMMER("Sommer", R.drawable.sunny_24px),
    AUTUMN("Herbst", R.drawable.autumn_24px);

    companion object {
        fun today(): Season = when (LocalDate.now().month.value) {
            in Month.MARCH.value..Month.MAY.value -> SPRING
            in Month.JUNE.value..Month.AUGUST.value -> SUMMER
            in Month.SEPTEMBER.value..Month.NOVEMBER.value -> AUTUMN
            else -> WINTER
        }
    }
}

@Serializable
sealed interface NavDest {

    @Serializable
    data class SpeciesDiscovered(val speciesId: Int) : NavDest

    @Serializable
    data class SpeciesPortrait(val speciesId: Int) : NavDest

    @Serializable
    data class SpeciesList(val season: Season) : NavDest

    @Serializable
    object Start : NavDest

    @Serializable
    object Splash : NavDest

    @Serializable
    object Discover : NavDest

    @Serializable
    data class FieldbookPortrait(val speciesId: Int) : NavDest

    @Serializable
    object FieldBookList : NavDest

    @Serializable
    object FieldBook : NavDest

    @Serializable
    object Privacy : NavDest

    @Serializable
    object Imprint : NavDest

    @Serializable
    object Accessibility : NavDest

    @Serializable
    object About : NavDest

    @Serializable
    object Feedback : NavDest
}

fun NavController.navigateToTab(route: Any) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id)
        launchSingleTop = true
    }
}

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DensityScaledContent {
                val scope = rememberCoroutineScope()
                val context = LocalContext.current
                val navController = rememberNavController()
                val fieldbookViewModel: FieldbookViewModel by viewModels()
                val seasonViewModel: SeasonViewModel by viewModels()

                val ttsModel: TTSViewModel by viewModels()

                val windowSizeClass = calculateWindowSizeClass(this)
                val orientation = LocalConfiguration.current.orientation
                val layoutConfig = LayoutConfig.create(windowSizeClass, orientation)
                val currentSeason by seasonViewModel.season.collectAsStateWithLifecycle()

                CompositionLocalProvider(LocalLayoutConfig provides layoutConfig) {
                    NaturblickTheme {
                        Scaffold(
                            contentWindowInsets = WindowInsets.navigationBars,
                            bottomBar = {
                                MainBottomBar(navController, fieldbookViewModel, layoutConfig)
                            }) { contentPadding ->

                            val modifier = Modifier
                                .background(MaterialTheme.colorScheme.background)
                                .padding(contentPadding)

                            val currentEntry by navController.currentBackStackEntryAsState()
                            LaunchedEffect(currentEntry?.id) {
                                ttsModel.stop()
                            }

                            NavHost(
                                navController = navController,
                                startDestination = NavDest.Start,
                                modifier = modifier
                            ) {
                                navigation<NavDest.Start>(startDestination = NavDest.Splash) {
                                    composable<NavDest.Splash> {
                                        SplashScreen(
                                            ttsModel,
                                            seasonViewModel,
                                            onNavigateToSpeciesList = { season ->
                                                navController.navigateToTab(
                                                    NavDest.SpeciesList(season)
                                                )
                                            },
                                            onNavigateToPrivacy = { navController.navigate(NavDest.Privacy) },
                                            onNavigateToCopyright = { navController.navigate(NavDest.Imprint) },
                                            onNavigateToAccessibility = {
                                                navController.navigate(
                                                    NavDest.Accessibility
                                                )
                                            },
                                            onNavigateToAbout = {
                                                navController.navigate(
                                                    NavDest.About
                                                )
                                            },
                                            onNavigateToFeedback = {
                                                navController.navigate(
                                                    NavDest.Feedback
                                                )
                                            })
                                    }
                                    composable<NavDest.Privacy> {
                                        PrivacyScreen(ttsModel) { navController.navigateUp() }
                                    }
                                    composable<NavDest.Imprint> {
                                        ImprintScreen(ttsModel) { navController.navigateUp() }
                                    }
                                    composable<NavDest.Accessibility> {
                                        AccessibilityScreen(
                                            ttsModel
                                        ) { navController.navigateUp() }
                                    }
                                    composable<NavDest.About> {
                                        AboutScreen(
                                            ttsModel
                                        ) { navController.navigateUp() }
                                    }
                                    composable<NavDest.Feedback> {
                                        FeedbackScreen(
                                            ttsModel
                                        ) { navController.navigateUp() }
                                    }
                                }
                                navigation<NavDest.Discover>(
                                    startDestination = NavDest.SpeciesList(
                                        currentSeason
                                    )
                                ) {
                                    composable<NavDest.SpeciesList> {
                                        SpeciesListScreen(
                                            ttsModel,
                                            fieldbookViewModel,
                                            seasonViewModel,
                                            onNavigateToSpeciesPortrait = { selectedSpecies ->
                                                navController.navigate(
                                                    route = NavDest.SpeciesPortrait(
                                                        selectedSpecies
                                                    )
                                                ) { launchSingleTop = true }
                                            },
                                            onNavigateToFieldbookPortrait = { selectedSpecies ->
                                                navController.navigate(
                                                    route = NavDest.FieldbookPortrait(
                                                        selectedSpecies
                                                    )
                                                ) { launchSingleTop = true }
                                            }
                                        )
                                    }
                                    composable<NavDest.SpeciesPortrait> { backStackEntry ->
                                        val speciesPortrait: NavDest.SpeciesPortrait =
                                            backStackEntry.toRoute()
                                        SpeciesPortraitScreen(
                                            speciesId = speciesPortrait.speciesId,
                                            ttsModel,
                                            onSpeciesDiscovered = { speciesId ->
                                                val observation = Observation(speciesId)
                                                scope.launch {
                                                    FieldbookDb.db(context).fieldbook()
                                                        .insertObservation(
                                                            observation
                                                        )
                                                }
                                                navController.navigate(
                                                    route = NavDest.SpeciesDiscovered(
                                                        speciesId
                                                    )
                                                ) { launchSingleTop = true }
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
                                            fieldbookViewModel,
                                            ttsModel,
                                            currentSeason = currentSeason,
                                            onReturn = {
                                                navController.popBackStack(
                                                    NavDest.SpeciesList(currentSeason),
                                                    false
                                                )
                                            }
                                        ) {
                                            scope.launch {
                                                FieldbookDb.db(context).fieldbook()
                                                    .deleteObservation(
                                                        discovered.speciesId
                                                    )
                                            }
                                            navController.popBackStack(
                                                NavDest.SpeciesList(currentSeason),
                                                false
                                            )
                                        }
                                    }
                                }
                                navigation<NavDest.FieldBook>(startDestination = NavDest.FieldBookList) {
                                    composable<NavDest.FieldBookList> {
                                        LaunchedEffect(Unit) {
                                            FieldbookDb.db(context).fieldbook().markAllSeen()
                                        }
                                        FieldbookScreen(
                                            fieldbookViewModel,
                                            ttsModel,
                                            onNavigateToFieldbookPortrait = { o ->
                                                navController.navigate(NavDest.FieldbookPortrait(o.speciesId)) {
                                                    launchSingleTop = true
                                                }
                                            },
                                            onNavigateToSpeciesList = {
                                                navController.navigateToTab(
                                                    NavDest.SpeciesList(currentSeason)
                                                )
                                            }
                                        )
                                    }
                                    composable<NavDest.FieldbookPortrait> { backStackEntry ->
                                        val speciesId: Int =
                                            backStackEntry.toRoute<NavDest.FieldbookPortrait>().speciesId
                                        FieldbookPortraitScreen(
                                            fieldbookViewModel,
                                            ttsModel = ttsModel,
                                            speciesId,
                                            onUndo = {
                                                scope.launch {
                                                    FieldbookDb.db(context).fieldbook()
                                                        .deleteObservation(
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

        }
    }

    @Composable
    private fun MainBottomBar(
        navHostController: NavHostController,
        fieldbookViewModel: FieldbookViewModel,
        layoutConfig: LayoutConfig
    ) {
        val currentDestination by navHostController.currentBackStackEntryAsState()
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .padding(vertical = layoutConfig.halfPadding, horizontal = layoutConfig.halfPadding)
        ) {
            NavigationBar {
                NavigationBarItem(
                    icon = {
                        Icon(
                            painterResource(R.drawable.home),
                            contentDescription = startNavTitle,
                            modifier = Modifier.size(layoutConfig.iconSize)
                        )
                    },
                    label = { Text(startNavTitle, fontSize = layoutConfig.navTextSize) },
                    selected = currentDestination?.destination?.hierarchy?.any {
                        it.hasRoute(NavDest.Start::class)
                    } ?: false,
                    onClick = {
                        navHostController.navigateToTab(NavDest.Start)
                    }
                )
                NavigationBarItem(
                    icon = {
                        Icon(
                            painterResource(R.drawable.discover),
                            contentDescription = speciesListNavTitle,
                            modifier = Modifier.size(layoutConfig.iconSize)
                        )
                    },
                    label = { Text(speciesListNavTitle, fontSize = layoutConfig.navTextSize) },
                    selected = currentDestination?.destination?.hierarchy?.any {
                        it.hasRoute(NavDest.Discover::class)
                    } ?: false,
                    onClick = {
                        navHostController.navigateToTab(NavDest.Discover)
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
                                contentDescription = fieldbookNavTitle,
                                modifier = Modifier.size(layoutConfig.iconSize)
                            )
                        }
                    },
                    label = {
                        Text(
                            fieldbookNavTitle,
                            textAlign = TextAlign.Center,
                            fontSize = layoutConfig.navTextSize,
                            lineHeight = layoutConfig.navTextSize
                        )
                    },
                    selected = currentDestination?.destination?.hierarchy?.any {
                        it.hasRoute(NavDest.FieldBook::class)
                    } ?: false,
                    onClick = {
                        navHostController.navigateToTab(NavDest.FieldBook)
                    }
                )
            }
        }
    }
}