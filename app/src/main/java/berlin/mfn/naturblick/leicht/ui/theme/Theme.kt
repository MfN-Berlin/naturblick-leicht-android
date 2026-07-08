package berlin.mfn.naturblick.leicht.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import berlin.mfn.naturblick.leicht.R

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

@Immutable
data class ColorFamily(
    val color: Color,
    val onColor: Color,
    val colorContainer: Color,
    val onColorContainer: Color
)

object NaturblickNavigationBarDefaults {
    @Composable
    fun itemColors() = NavigationBarItemDefaults.colors(
        selectedIconColor = MaterialTheme.colorScheme.secondaryContainer,
        selectedTextColor = MaterialTheme.colorScheme.secondaryContainer,
        unselectedIconColor = MaterialTheme.colorScheme.secondaryContainer,
        unselectedTextColor = MaterialTheme.colorScheme.secondaryContainer,
        indicatorColor = signalDarkFun
    )
}

object NaturblickCardDefaults {
    @Composable
    fun colors() = CardDefaults.cardColors(
        containerColor = sleep50,
        contentColor = MaterialTheme.colorScheme.secondaryContainer
    )
}


@Composable
fun NaturblickTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable() () -> Unit
) {
    val colorScheme = when {
        darkTheme -> darkScheme
        else -> lightScheme
    }

    val Lato = Font(R.font.lato_regular, FontWeight.Normal)
    val LatoBlack = Font(R.font.lato_black, weight = FontWeight.Black)
    val LatoItalic = Font(R.font.lato_italic, style = FontStyle.Italic)
    val FamilyLato = FontFamily(Lato, LatoBlack, LatoItalic)

    val AppTypography = Typography().run {
        copy(
            displayLarge = displayLarge.copy(fontFamily = FamilyLato),
            displayMedium = displayMedium.copy(fontFamily = FamilyLato),
            displaySmall = displaySmall.copy(fontFamily = FamilyLato),
            headlineLarge = headlineLarge.copy(fontFamily = FamilyLato),
            headlineMedium = headlineMedium.copy(fontFamily = FamilyLato),
            headlineSmall = headlineSmall.copy(fontFamily = FamilyLato),
            titleLarge = titleLarge.copy(fontFamily = FamilyLato),
            titleMedium = titleMedium.copy(fontFamily = FamilyLato),
            titleSmall = titleSmall.copy(fontFamily = FamilyLato),
            bodyLarge = bodyLarge.copy(fontFamily = FamilyLato),
            bodyMedium = bodyMedium.copy(fontFamily = FamilyLato),
            bodySmall = bodySmall.copy(fontFamily = FamilyLato),
            labelLarge = labelLarge.copy(fontFamily = FamilyLato),
            labelMedium = labelMedium.copy(fontFamily = FamilyLato),
            labelSmall = labelSmall.copy(fontFamily = FamilyLato)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = shapes,
        content = content
    )
}
