package berlin.mfn.naturblick.leicht.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.Hyphens
import androidx.compose.ui.text.style.LineBreak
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
@Composable
fun NaturblickTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable() () -> Unit
) {
    val colorScheme = when {
        darkTheme -> lightScheme
        else -> lightScheme
    }

    val Lato = Font(R.font.lato_regular, FontWeight.Normal)
    val LatoBlack = Font(R.font.lato_black, weight = FontWeight.Black)
    val LatoItalic = Font(R.font.lato_italic, style = FontStyle.Italic)
    val FamilyLato = FontFamily(Lato, LatoBlack, LatoItalic)

    val AppTypography = Typography().run {
        copy(
            displayLarge = displayLarge.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            displayMedium = displayMedium.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            displaySmall = displaySmall.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            headlineLarge = headlineLarge.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            headlineMedium = headlineMedium.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            headlineSmall = headlineSmall.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            titleLarge = titleLarge.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            titleMedium = titleMedium.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            titleSmall = titleSmall.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            bodyLarge = bodyLarge.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Paragraph),
            bodyMedium = bodyMedium.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Paragraph),
            bodySmall = bodySmall.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Paragraph),
            labelLarge = labelLarge.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            labelMedium = labelMedium.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading),
            labelSmall = labelSmall.copy(fontFamily = FamilyLato, hyphens = Hyphens.Auto, lineBreak = LineBreak.Heading)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
