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
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val impressumTitle = "Impressum"
val impressumBlocks = listOf(
    textBlock {
        line("Museum für Naturkunde")
        line("Leibniz-Institut für Evolutions- und Biodiversitätsforschung")
        line("Invalidenstraße 43")
        line("10115 Berlin, Germany")
    },
    textBlock {
        line("Landesunmittelbare rechtsfähige Stiftung des öffentlichen Rechts")
    },
    textBlock {
        line("Telefon: +49 (0)30 2093-8591")
        line("Fax: +49 (0)30 2093-8561")
        paragraph()
        line {
            append("E-Mail: ")
            withLink(LinkAnnotation.Url("mailto:info@mfn.berlin")) {
                append("info(at)mfn.berlin")
            }
        }
        line {
            append("Internet: ")
            withLink(LinkAnnotation.Url("https://www.museumfuernaturkunde.berlin")) {
                append("https://www.museumfuernaturkunde.berlin")
            }
        }
    },
    textBlock(subtitle = "Vertretungsberechtigte Person") {
        line("Prof. Johannes Vogel, PhD (Generaldirektor)")
    },
    textBlock(subtitle = "Zuständige Aufsichtsbehörde") {
        line("Senatsverwaltung für Wirtschaft, Technologie und Forschung")
        line("Martin-Luther-Straße 105, 10825 Berlin")
    },
    textBlock(subtitle = "Inhaltlich Verantwortliche gemäß § 55 Abs. 2 RStV") {
        line("Ulrike Sturm")
    },
    textBlock {
        line {
            append("Weitere Informationen ")
            withLink(LinkAnnotation.Url("https://naturblick.museumfuernaturkunde.berlin/about?lang=de")) {
                append("hier")
            }
            append(".")
        }
    }
)

val impressumAdditionalBlocks = listOf(
    textBlock(title = "Weitere Bestimmungen", subtitle = "Copyright") {
        line("Alle Inhalte, Bilder oder Grafiken sind urheberrechtlich geschützt und dürfen nur mit schriftlicher Genehmigung des jeweiligen Rechteinhabers verwendet werden.")
    },
    textBlock(subtitle = "Haftung für Inhalte") {
        line("Die Inhalte unserer Seiten wurden mit größter Sorgfalt erstellt.")
        line("Für die Richtigkeit, Vollständigkeit und Aktualität der Inhalte können wir jedoch keine Gewähr übernehmen.")
        paragraph()
        line("Als Diensteanbieter sind wir gemäß § 6 Abs.1 MDStV und § 7 Abs.1 TMG für eigene Inhalte auf diesen Seiten nach den allgemeinen Gesetzen verantwortlich.")
        line("Diensteanbieter sind jedoch nicht verpflichtet, die von ihnen übermittelten oder gespeicherten fremden Informationen zu überwachen oder nach Umständen zu forschen, die auf eine rechtswidrige Tätigkeit hinweisen.")
        line("Verpflichtungen zur Entfernung oder Sperrung der Nutzung von Informationen nach den allgemeinen Gesetzen bleiben hiervon unberührt.")
        line("Eine diesbezügliche Haftung ist jedoch erst ab dem Zeitpunkt der Kenntnis einer konkreten Rechtsverletzung möglich.")
        line("Bei Bekanntwerden von entsprechenden Rechtsverletzungen werden wir diese Inhalte umgehend entfernen.")
    },
    textBlock(subtitle = "Urheberrecht") {
        line("Die Betreiber der Seiten sind bemüht, stets die Urheberrechte Anderer zu beachten bzw. auf selbst erstellte sowie lizenzfreie Werke zurückzugreifen.")
        paragraph()
        line("Die durch die Seitenbetreiber erstellten Inhalte und Werke auf diesen Seiten unterliegen dem deutschen Urheberrecht.")
        line("Beiträge Dritter sind als solche gekennzeichnet.")
        line("Die Vervielfältigung, Bearbeitung, Verbreitung und jede Art der Verwertung außerhalb der Grenzen des Urheberrechtes bedürfen der schriftlichen Zustimmung des jeweiligen Autors bzw. Erstellers.")
        line("Downloads und Kopien dieser Seite sind nur für den privaten, nicht kommerziellen Gebrauch gestattet.")
    }
)

val copyrightAudioBlock = textBlock(subtitle = "Urheberrecht Audioaufnahmen")

val liabilityBlock = textBlock(subtitle = "Allgemeiner Haftungsausschluss") {
    line {
        append("Über die weiter oben dargelegten Punkte hinaus gilt für alle Seiten dieses Webauftritts der allgemeine ")
        withLink(LinkAnnotation.Url("https://www.disclaimer.de/disclaimer.htm")) {
            append("Haftungsausschluss")
        }
        append(".")
    }
    paragraph()
    line("© Museum für Naturkunde Berlin")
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
            iconId = null,
            ttsModel = ttsModel,
            title = impressumTitle,
            tts = buildString {
                appendLine(impressumTitle)
                append(impressumBlocks.ttsText)
                append(impressumAdditionalBlocks.ttsText)
                append(copyrightAudioBlock.ttsText)
                for (species in speciesList) {
                    species.audioAsset?.let {
                        appendLine("${species.name}: Aufnahme: ${it.author}, Quelle: ${it.copyright.sourceName}, Lizenz: ${it.license}.")
                    }
                }
                append(liabilityBlock.ttsText)
            }
        )
        TextBlocks(impressumBlocks)
        TextBlocks(impressumAdditionalBlocks)
        TextBlock(copyrightAudioBlock) {
            Column {
                for (species in speciesList) {
                    species.audioAsset?.let {
                        Text("${species.name}:")
                        CopyrightText(it.copyright, false, audio = true)
                    }
                }
            }
        }
        TextBlock(liabilityBlock)
        IconButton(
            text = back,
            resourceId = R.drawable.arrow_back_24px,
            onClick = toStart,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}
