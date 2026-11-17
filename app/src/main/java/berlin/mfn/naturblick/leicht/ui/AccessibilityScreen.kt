/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.BuildConfig
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import java.net.URLEncoder

const val accessibilityTitle = "Barriere-Freiheit"

fun feedbackMailUrl(subject: String = "Feedback"): String {
    val body = "App-Version: ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})\n" +
        "(bitte nicht entfernen)\n\n"
    val encode = { text: String -> URLEncoder.encode(text, "UTF-8").replace("+", "%20") }
    return "mailto:naturblick@mfn.berlin?subject=${encode(subject)}&body=${encode(body)}"
}
private val accessibilityBlocks = listOf(
    textBlock {
        line("Wir wollen die App barrierefrei zugänglich machen.")
        line("Rechtsgrundlage sind das Behindertengleichstellungsgesetz (BGG) und die Barrierefreie-Informationstechnik-Verordnung (BITV 2.0).")
    },
    textBlock(subtitle = "Feedback und Kontakt") {
        line("Hast du Probleme mit der Barriere-Freiheit?")
        line("Hast du Fragen zur Barriere-Freiheit?")
        line("Dann kannst du uns gerne kontaktieren.")
        paragraph()
        line {
            withLink(LinkAnnotation.Url(feedbackMailUrl())) {
                append("naturblick@mfn.berlin")
            }
        }
        paragraph()
        line("Museum für Naturkunde")
        line("Leibniz-Institut für Evolutions- und Biodiversitätsforschung")
        line("Invalidenstraße 43")
        line("10115 Berlin, Germany")
        paragraph()
        line("+49 (0)30 889140-8591")
    },
    textBlock(subtitle = "Schlichtung") {
        line("Wir möchten deine Fragen gut beantworten.")
        line("Wir antworten normalerweise innerhalb von 3 Wochen.")
        lineWithBold("Du hast", "keine", "Antwort bekommen?")
        lineWithBold("Oder du bist mit unserer Antwort", "nicht", "zufrieden?")
        line("Dann kannst du dich an die Schlichtungsstelle wenden.")
        line("Die Schlichtungsstelle hilft Menschen mit Behinderungen.")
        line("Sie schaut sich deinen Fall an.")
        line("Sie versucht, gemeinsam mit allen Beteiligten eine gute Lösung zu finden.")
    },
    textBlock(subtitle = "So erreichst du die Schlichtungsstelle") {
        line("Schlichtungsstelle zum Behindertengleichstellungsgesetz")
        line("Beim Beauftragten der Bundesregierung für die Belange von Menschen mit Behinderungen")
        line("Mauerstraße 53")
        line("10117 Berlin")
        line("Telefon: 030 18 527-2805")
        line("Telefax: 030 18 527-2901")
        line {
            append("E-Mail: ")
            withLink(LinkAnnotation.Url("mailto:info@schlichtungsstelle-bgg.de")) {
                append("info@schlichtungsstelle-bgg.de")
            }
        }
        line {
            append("Internet: ")
            withLink(LinkAnnotation.Url("https://www.schlichtungsstelle-bgg.de")) {
                append("www.schlichtungsstelle-bgg.de")
            }
        }
    },
    textBlock(subtitle = "Du möchtest Hilfe von der Schlichtungsstelle") {
        line("Dann kannst du einen Antrag stellen.")
        line("Das geht auf verschiedene Arten:")
        paragraph()
        line("• Du füllst ein Formular im Internet aus.")
        line("• Du schickst einen Brief.")
        line("• Du schreibst eine E-Mail.")
        line("• Du gehst persönlich zur Schlichtungsstelle.")
        paragraph()
        line("Die Schlichtungsstelle erklärt dir, wie das geht.")
    },
    textBlock(subtitle = "Datum der Erklärung") {
        line("Die Erklärung wurde am 21.08.2026 erstellt.")
    }
)

@Composable
fun AccessibilityScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
    val layoutConfig = LocalLayoutConfig.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
    ) {
        DefaultHeaderLayout(
            iconId = null,
            ttsModel = ttsModel,
            title = accessibilityTitle,
            tts = buildString {
                appendLine(accessibilityTitle)
                append(accessibilityBlocks.ttsText)
            }
        )
        TextBlocks(accessibilityBlocks)
        IconButton(
            text = back,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}
