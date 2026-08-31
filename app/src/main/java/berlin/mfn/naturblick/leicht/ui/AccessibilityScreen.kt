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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.startNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.util.appendLineWithBold
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

private val accessibility = "Barriere-Freiheit"
private val accessibilityText = buildAnnotatedString {
    appendLine(
        "Wir wollen die App barrierefrei zugänglich machen.\n" +
                "Rechtsgrundlage sind das Behindertengleichstellungsgesetz (BGG) und die Barrierefreie-Informationstechnik-Verordnung (BITV 2.0).\n" +
                " \n"
    )

    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        appendLine("Feedback und Kontakt\n")
    }

    appendLine(
        "Hast du Probleme mit der Barriere-Freiheit?\n" +
                "Hast du Fragen zur Barriere-Freiheit?\n" +
                "Dann kannst du uns gerne kontaktieren.\n\n" +
                "Museum für Naturkunde\n" +
                "Leibniz-Institut für Evolutions- und Biodiversitätsforschung\n" +
                "Invalidenstraße 43\n" +
                "10115 Berlin, Germany\n\n" +
                "+49 (0)30 889140-8591\n"
    )
    withLink(LinkAnnotation.Url("mailto:naturblick@mfn.berlin")) {
        appendLine("naturblick@mfn.berlin\n")
    }

    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("Schlichtung\n")
    }
    appendLine(
        "Wir möchten deine Fragen gut beantworten.\n" +
                "Wir antworten normalerweise innerhalb von 3 Wochen."
    )
    appendLineWithBold("Du hast", "keine", "Antwort bekommen?")
    appendLineWithBold(
        "Oder du bist mit unserer Antwort", "nicht", "zufrieden?"
    )
    appendLine(
        "Dann kannst du dich an die Schlichtungsstelle wenden.\n" +
                "Die Schlichtungsstelle hilft Menschen mit Behinderungen.\n" +
                "Sie schaut sich deinen Fall an.\n" +
                "Sie versucht, gemeinsam mit allen Beteiligten eine gute Lösung zu finden.\n"
    )

    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("So erreichst du die Schlichtungsstelle\n")
    }
    append(
        "Schlichtungsstelle zum Behindertengleichstellungsgesetz\n" +
                "Beim Beauftragten der Bundesregierung für die Belange von Menschen mit Behinderungen\n" +
                "Mauerstraße 53\n" +
                "10117 Berlin\n" +
                "Telefon: 030 18 527-2805\n" +
                "Telefax: 030 18 527-2901\n" +
                "E-Mail: "
    )
    withLink(LinkAnnotation.Url("mailto:info@schlichtungsstelle-bgg.de")) {
        appendLine("info@schlichtungsstelle-bgg.de")
    }

    append("Internet: ")

    withLink(LinkAnnotation.Url("https://www.schlichtungsstelle-bgg.de")) {
        appendLine("www.schlichtungsstelle-bgg.de")
    }
    appendLine()


    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("Du möchtest Hilfe von der Schlichtungsstelle\n")
    }
    appendLine(
        "Dann kannst du einen Antrag stellen.\n" +
                "Das geht auf verschiedene Arten:\n\n" +
                "• Du füllst ein Formular im Internet aus.\n" +
                "• Du schickst einen Brief.\n" +
                "• Du schreibst eine E-Mail.\n" +
                "• Du gehst persönlich zur Schlichtungsstelle.\n\n" +
                "Die Schlichtungsstelle erklärt dir, wie das geht.\n\n"
    )
    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("Datum der Erklärung\n")
    }
    appendLine("Die Erklärung wurde am 21.08.2026 erstellt.")
}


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
            iconId = R.drawable.outline_info_24,
            ttsModel = ttsModel,
            title = startNavTitle,
            tts = buildString {
                appendLine(accessibility)
                appendLine(accessibilityText)
            }
        )
        Div(accessibility, accessibilityText, layoutConfig)
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}