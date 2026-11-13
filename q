[1mdiff --git a/app/src/main/java/berlin/mfn/naturblick/leicht/MainActivity.kt b/app/src/main/java/berlin/mfn/naturblick/leicht/MainActivity.kt[m
[1mindex dc6884b..0c6962f 100644[m
[1m--- a/app/src/main/java/berlin/mfn/naturblick/leicht/MainActivity.kt[m
[1m+++ b/app/src/main/java/berlin/mfn/naturblick/leicht/MainActivity.kt[m
[36m@@ -42,6 +42,8 @@[m [mimport androidx.compose.ui.unit.dp[m
 import androidx.lifecycle.compose.collectAsStateWithLifecycle[m
 import androidx.navigation.NavDestination.Companion.hasRoute[m
 import androidx.navigation.NavDestination.Companion.hierarchy[m
[32m+[m[32mimport androidx.navigation.NavController[m
[32m+[m[32mimport androidx.navigation.NavGraph.Companion.findStartDestination[m
 import androidx.navigation.NavHostController[m
 import androidx.navigation.compose.NavHost[m
 import androidx.navigation.compose.composable[m
[36m@@ -138,6 +140,13 @@[m [msealed interface NavDest {[m
     object About : NavDest[m
 }[m
 [m
[32m+[m[32mfun NavController.navigateToTab(route: Any) {[m
[32m+[m[32m    navigate(route) {[m
[32m+[m[32m        popUpTo(graph.findStartDestination().id)[m
[32m+[m[32m        launchSingleTop = true[m
[32m+[m[32m    }[m
[32m+[m[32m}[m
[32m+[m
 class MainActivity : ComponentActivity() {[m
 [m
     @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)[m
[36m@@ -187,7 +196,7 @@[m [mclass MainActivity : ComponentActivity() {[m
                                             ttsModel,[m
                                             seasonViewModel,[m
                                             onNavigateToSpeciesList = { season ->[m
[31m-                                                navController.navigate([m
[32m+[m[32m                                                navController.navigateToTab([m
                                                     NavDest.SpeciesList(season)[m
                                                 )[m
                                             },[m
[36m@@ -205,20 +214,20 @@[m [mclass MainActivity : ComponentActivity() {[m
                                             })[m
                                     }[m
                                     composable<NavDest.Privacy> {[m
[31m-                                        PrivacyScreen(ttsModel) { navController.navigate(NavDest.Start) }[m
[32m+[m[32m                                        PrivacyScreen(ttsModel) { navController.navigateUp() }[m
                                     }[m
                                     composable<NavDest.Imprint> {[m
[31m-                                        ImprintScreen(ttsModel) { navController.navigate(NavDest.Start) }[m
[32m+[m[32m                                        ImprintScreen(ttsModel) { navController.navigateUp() }[m
                                     }[m
                                     composable<NavDest.Accessibility> {[m
                                         AccessibilityScreen([m
                                             ttsModel[m
[31m-                                        ) { navController.navigate(NavDest.Start) }[m
[32m+[m[32m                                        ) { navController.navigateUp() }[m
                                     }[m
                                     composable<NavDest.About> {[m
                                         AboutScreen([m
                                             ttsModel[m
[31m-                                        ) { navController.navigate(NavDest.Start) }[m
[32m+[m[32m                                        ) { navController.navigateUp() }[m
                                     }[m
                                 }[m
                                 navigation<NavDest.Discover>([m
[36m@@ -236,14 +245,14 @@[m [mclass MainActivity : ComponentActivity() {[m
                                                     route = NavDest.SpeciesPortrait([m
                                                         selectedSpecies[m
                                                     )[m
[31m-                                                )[m
[32m+[m[32m                                                ) { launchSingleTop = true }[m
                                             },[m
                                             onNavigateToFieldbookPortrait = { selectedSpecies ->[m
                                                 navController.navigate([m
                                                     route = NavDest.FieldbookPortrait([m
                                                         selectedSpecies[m
                                                     )[m
[31m-                                                )[m
[32m+[m[32m                                                ) { launchSingleTop = true }[m
                                             }[m
                                         )[m
                                     }[m
[36m@@ -265,7 +274,7 @@[m [mclass MainActivity : ComponentActivity() {[m
                                                     route = NavDest.SpeciesDiscovered([m
                                                         speciesId[m
                                                     )[m
[31m-                                                )[m
[32m+[m[32m                                                ) { launchSingleTop = true }[m
                                             }[m
                                         ) {[m
                                             navController.navigateUp()[m
[36m@@ -292,7 +301,10 @@[m [mclass MainActivity : ComponentActivity() {[m
                                                         discovered.speciesId[m
                                                     )[m
                                             }[m
[31m-                                            navController.navigate(NavDest.SpeciesList(currentSeason))[m
[32m+[m[32m                                            navController.popBackStack([m
[32m+[m[32m                                                NavDest.SpeciesList(currentSeason),[m
[32m+[m[32m                                                false[m
[32m+[m[32m                                            )[m
                                         }[m
                                     }[m
                                 }[m
[36m@@ -305,10 +317,12 @@[m [mclass MainActivity : ComponentActivity() {[m
                                             fieldbookViewModel,[m
                                             ttsModel,[m
                                             onNavigateToFieldbookPortrait = { o ->[m
[31m-                                                navController.navigate(NavDest.FieldbookPortrait(o.speciesId))[m
[32m+[m[32m                                                navController.navigate(NavDest.FieldbookPortrait(o.speciesId)) {[m
[32m+[m[32m                                                    launchSingleTop = true[m
[32m+[m[32m                                                }[m
                                             },[m
                                             onNavigateToSpeciesList = {[m
[31m-                                                navController.navigate([m
[32m+[m[32m                                                navController.navigateToTab([m
                                                     NavDest.SpeciesList(currentSeason)[m
                                                 )[m
                                             }[m
[36m@@ -371,7 +385,7 @@[m [mclass MainActivity : ComponentActivity() {[m
                         it.hasRoute(NavDest.Start::class)[m
                     } ?: false,[m
                     onClick = {[m
[31m-                        navHostController.navigate(NavDest.Start)[m
[32m+[m[32m                        navHostController.navigateToTab(NavDest.Start)[m
                     }[m
                 )[m
                 NavigationBarItem([m
[36m@@ -387,7 +401,7 @@[m [mclass MainActivity : ComponentActivity() {[m
                         it.hasRoute(NavDest.Discover::class)[m
                     } ?: false,[m
                     onClick = {[m
[31m-                        navHostController.navigate(NavDest.Discover)[m
[32m+[m[32m                        navHostController.navigateToTab(NavDest.Discover)[m
                     }[m
                 )[m
                 NavigationBarItem([m
[36m@@ -422,7 +436,7 @@[m [mclass MainActivity : ComponentActivity() {[m
                         it.hasRoute(NavDest.FieldBook::class)[m
                     } ?: false,[m
                     onClick = {[m
[31m-                        navHostController.navigate(NavDest.FieldBook)[m
[32m+[m[32m                        navHostController.navigateToTab(NavDest.FieldBook)[m
                     }[m
                 )[m
             }[m
