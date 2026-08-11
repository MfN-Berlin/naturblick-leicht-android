package berlin.mfn.naturblick.leicht.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import berlin.mfn.naturblick.leicht.R

private val lightScheme = lightColorScheme(
    primary = sleep50,
    onPrimary = black,
    surfaceContainer = sleep900,
    secondaryContainer = sleep50,
    surfaceContainerHighest = white,
    onSurface = black,
    onSurfaceVariant = white,
    secondary = sleep50,
    onSecondary = black,
    background = sleep500,
    onBackground = white,
    tertiaryContainer = white,
    onTertiaryContainer = black,
)

private val darkScheme = darkColorScheme()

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
        content = content
    )
}
