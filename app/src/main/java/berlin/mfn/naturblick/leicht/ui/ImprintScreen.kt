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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.startNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val impressum = "Impressum"
val impressumText = buildAnnotatedString {
    appendLine("Museum für Naturkunde\nLeibniz-Institut für Evolutions- und Biodiversitätsforschung\nInvalidenstraße 43\n10115 Berlin, Germany\n")
    appendLine("Landesunmittelbare rechtsfähige Stiftung des öffentlichen Rechts\n")
    appendLine("Telefon: +49 (0)30 2093-8591\nFax: +49 (0)30 2093-8561\n")
    append("E-Mail: ")
    withLink(LinkAnnotation.Url("mailto:info@mfn.berlin")) {
        appendLine("info(at)mfn.berlin")
    }
    append("Internet: ")
    withLink(LinkAnnotation.Url("https://www.museumfuernaturkunde.berlin")) {
        append("https://www.museumfuernaturkunde.berlin")
    }
    appendLine("\n")
    appendLine("Vertretungsberechtigte Person\nProf. Johannes Vogel, PhD (Generaldirektor),\nStephan Junker (Geschäftsführer)\n")
    appendLine("Zuständige Aufsichtsbehörde\nSenatsverwaltung für Wirtschaft, Technologie und Forschung\nMartin-Luther-Straße 105, 10825 Berlin\n")
    appendLine("Inhaltlich Verantwortliche gemäß § 55 Abs. 2 RStV\nUlrike Sturm\n")
    appendLine("Umsatzsteuer-Identifikationsnummer gemäß § 27 a Umsatzsteuergesetz\nDE262426477\nBankverbindung\nBerliner Bank AG\nKonto-Nummer: 512 087 800\nBankleitzahl: 100 708 48\nIBAN: DE40 1007 0848 051 2087 800\nBIC/SWIFT: DEUTDEDB110\n")
    append("Weitere Informationen ")
    withLink(LinkAnnotation.Url("https://naturblick.museumfuernaturkunde.berlin/about?lang=de")) {
        append("hier")
    }
    append(".")
}

val impressumAdditional = "Weitere Bestimmungen"
val impressumAdditionalText = buildAnnotatedString {
    appendLine("Copyright\n")
    appendLine("Alle Inhalte, Bilder oder Grafiken sind urheberrechtlich geschützt und dürfen nur mit schriftlicher Genehmigung des jeweiligen Rechteinhabers verwendet werden.\n")
    appendLine("Haftung für Inhalte\n")
    appendLine("Die Inhalte unserer Seiten wurden mit größter Sorgfalt erstellt. Für die Richtigkeit, Vollständigkeit und Aktualität der Inhalte können wir jedoch keine Gewähr übernehmen.\n")
    appendLine("Als Diensteanbieter sind wir gemäß § 6 Abs.1 MDStV und § 7 Abs.1 TMG für eigene Inhalte auf diesen Seiten nach den allgemeinen Gesetzen verantwortlich. Diensteanbieter sind jedoch nicht verpflichtet, die von ihnen übermittelten oder gespeicherten fremden Informationen zu überwachen oder nach Umständen zu forschen, die auf eine rechtswidrige Tätigkeit hinweisen. Verpflichtungen zur Entfernung oder Sperrung der Nutzung von Informationen nach den allgemeinen Gesetzen bleiben hiervon unberührt. Eine diesbezügliche Haftung ist jedoch erst ab dem Zeitpunkt der Kenntnis einer konkreten Rechtsverletzung möglich. Bei Bekanntwerden von entsprechenden Rechtsverletzungen werden wir diese Inhalte umgehend entfernen.\n")
    appendLine("Urheberrecht\n")
    appendLine("Die Betreiber der Seiten sind bemüht, stets die Urheberrechte Anderer zu beachten bzw. auf selbst erstellte sowie lizenzfreie Werke zurückzugreifen.\n")
    append("Die durch die Seitenbetreiber erstellten Inhalte und Werke auf diesen Seiten unterliegen dem deutschen Urheberrecht. Beiträge Dritter sind als solche gekennzeichnet. Die Vervielfältigung, Bearbeitung, Verbreitung und jede Art der Verwertung außerhalb der Grenzen des Urheberrechtes bedürfen der schriftlichen Zustimmung des jeweiligen Autors bzw. Erstellers. Downloads und Kopien dieser Seite sind nur für den privaten, nicht kommerziellen Gebrauch gestattet.")
}

val copyrightAudio = "Urheberrecht Audioaufnahmen"
val liability = buildAnnotatedString {
    appendLine("Allgemeiner Haftungsausschluss\n")
    append("Über die weiter oben dargelegten Punkte hinaus gilt für alle Seiten dieses Webauftritts der allgemeine ")
    withLink(LinkAnnotation.Url("https://www.disclaimer.de/disclaimer.htm")) {
        append("Haftungsausschluss")
    }
    appendLine(".\n")
    append("© Museum für Naturkunde Berlin")
}

@Composable
fun ImprintScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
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
                appendLine(impressum)
                appendLine(impressumText)
                appendLine(impressumAdditional)
                appendLine(impressumAdditionalText)
                appendLine(copyrightAudio)
                for (species in speciesList) {
                    species.audioAsset?.let {
                        appendLine("${species.name}: Aufnahme von ${it.author} ${it.license}")
                    }
                }
                appendLine()
                appendLine(liability)
            }
        )
        Div(impressum, impressumText, layoutConfig)
        Div(impressumAdditional, impressumAdditionalText, layoutConfig)
        Column {
            Text(copyrightAudio)
            for (species in speciesList) {
                species.audioAsset?.let {
                    Text("${species.name}:")
                    CopyrightText(it.copyright, true, OnBlueLinkStyle)
                }
            }
        }
        Text(liability)
        IconButton(
            text = startNavTitle,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}