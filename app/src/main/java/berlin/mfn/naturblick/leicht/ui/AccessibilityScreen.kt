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
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

private val accessibility = "Barrierefreiheit"
private val accessibilityText = buildAnnotatedString {
    appendLine(
        "Wir wollen die App barrierefrei zugänglich zu machen. \n" +
                "Rechtsgrundlage sind das Behindertengleichstellungsgesetz (BGG) und die Barrierefreie-Informationstechnik-Verordnung (BITV 2.0).\n" +
                " \n"
    )

    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        appendLine("Feedback und Kontakt\n")
    }

    appendLine(
        "Haben Sie Probleme mit der Barrierefreiheit?\n" +
                "Haben Sie Fragen zur Barrierefreiheit?\n" +
                "Dann können Sie uns gerne kontaktieren.\n\n" +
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
        "Wir möchten Ihre Fragen gut beantworten.\n" +
                "Wir antworten normalerweise innerhalb von 3 Wochen.\n" +
                "Sie haben keine Antwort bekommen?\n" +
                "Oder Sie sind mit unserer Antwort nicht zufrieden?\n" +
                "Dann können Sie sich an die Schlichtungsstelle wenden.\n" +
                "Die Schlichtungsstelle hilft Menschen mit Behinderungen.\n" +
                "Sie schaut sich Ihren Fall an.\n" +
                "Sie versucht, gemeinsam mit allen Beteiligten eine gute Lösung zu finden.\n"
    )

    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("So erreichen Sie die Schlichtungsstelle\n")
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
        appendLine("Sie möchten Hilfe von der Schlichtungsstelle\n")
    }
    appendLine(
        "Dann können Sie einen Antrag stellen.\n" +
                "Das geht auf verschiedene Arten:\n\n" +
                "• Sie füllen ein Formular im Internet aus.\n" +
                "• Sie schicken einen Brief.\n" +
                "• Sie schreiben eine E-Mail.\n" +
                "• Sie gehen persönlich zur Schlichtungsstelle.\n\n" +
                "Die Schlichtungsstelle erklärt Ihnen, wie das geht.\n\n"
    )
    withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
        appendLine("Datum der Erklärung\n")
    }
    appendLine("Die Erklärung wurde am 21.08.2026 erstellt.")
}


@Composable
fun AccessibilityScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = edgePadding, vertical = defaultPadding),
        verticalArrangement = Arrangement.spacedBy(defaultPadding)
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
        Div(accessibility, accessibilityText)
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}