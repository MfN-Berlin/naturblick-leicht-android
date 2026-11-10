package berlin.mfn.naturblick.leicht.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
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
    tertiaryContainer = sleep700,
    onTertiaryContainer = white,
)

private fun TextStyle.bigger(factor: Float = 1.6f): TextStyle = copy(
    fontSize = fontSize * factor,
    lineHeight = lineHeight * factor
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

    val FiraGO = Font(R.font.firago_regular, FontWeight.Normal)
    val FiraGOBold = Font(R.font.firago_bold, weight = FontWeight.Bold)
    val FiraGOItalic = Font(R.font.firago_italic, style = FontStyle.Italic)
    val FamilyFiraGO = FontFamily(FiraGO, FiraGOBold, FiraGOItalic)

    val AppTypography = Typography().run {
        copy(
            displayLarge = displayLarge.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            displayMedium = displayMedium.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            displaySmall = displaySmall.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            headlineLarge = headlineLarge.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            headlineMedium = headlineMedium.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            headlineSmall = headlineSmall.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            titleLarge = titleLarge.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            titleMedium = titleMedium.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            titleSmall = titleSmall.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            bodyLarge = bodyLarge.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Paragraph
            ),
            bodyMedium = bodyMedium.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Paragraph
            ),
            bodySmall = bodySmall.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Paragraph
            ),
            labelLarge = labelLarge.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            labelMedium = labelMedium.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            ),
            labelSmall = labelSmall.bigger().copy(
                fontFamily = FamilyFiraGO,
                hyphens = Hyphens.Auto,
                lineBreak = LineBreak.Heading
            )
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}
