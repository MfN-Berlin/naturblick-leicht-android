/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.withLink
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesImage
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val feedbackTitle = "Feedback und Umfrage"

private val feedbackBlocks = listOf(
    textBlock {
        line("Sie können uns Feedback geben.")
        line {
            append("Dafür können Sie uns eine ")
            withLink(LinkAnnotation.Url(feedbackMailUrl())) {
                append("E-Mail")
            }
            append(" schreiben.")
        }
        line("Wenn Sie uns eine E-Mail schreiben, bekommen wir zum Beispiel:")
        paragraph()
        line("• Ihre E-Mail-Adresse,")
        line("• Ihren Namen, wenn Sie ihn angeben,")
        line("• den Inhalt Ihrer Nachricht.")
        paragraph()
        line("Wir nutzen diese Daten, um Ihr Feedback zu bearbeiten.")
        line("Wir antworten Ihnen auf Ihre E-Mail.")
        line("Wir löschen Ihre Daten, sobald sie nicht mehr benötigt werden.")
        paragraph()
        line("Begleit-Personen können an einer Umfrage teilnehmen.")
        line("Für die Umfrage nutzen wir LamaPoll.")
        line("Wir möchten wissen:")
        paragraph()
        line("• Wer hat die App genutzt?")
        line("• Wie war die Nutzung der App?")
        line("• Was war gut?")
        line("• Was war schwierig?")
        line("• Welche Ideen gibt es für die App?")
        paragraph()
        line("Die Antworten nutzen wir, um die App zu verbessern.")
        line("Wir nutzen die Antworten auch für Berichte und Veröffentlichungen.")
        line("Dabei veröffentlichen wir keine Namen und keine E-Mail-Adressen.")
        line("Die Antworten werden so ausgewertet, dass einzelne Personen möglichst nicht erkannt werden können.")
    }
)

private val feedbackImage = SpeciesImage(
    resourceId = R.drawable.two_birds,
    license = "CC BY-SA 4.0",
    author = "Giles Laurent",
    url = "https://commons.wikimedia.org/wiki/User:Giles_Laurent".toUri(),
    authorUrl = "https://commons.wikimedia.org/wiki/User:Giles_Laurent".toUri()
)

@Composable
fun FeedbackScreen(ttsModel: TTSViewModel, toStart: () -> Unit) {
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
            title = feedbackTitle,
            tts = buildString {
                appendLine(feedbackTitle)
                append(feedbackBlocks.ttsText)
            }
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            DefaultLayout(
                modifier = Modifier.padding(layoutConfig.defaultPadding),
                image = feedbackImage,
                ttsModel = ttsModel
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.doublePadding)) {
                    TextBlocks(feedbackBlocks)
                    IconButton(
                        text = back,
                        resourceId = R.drawable.arrow_back_24px,
                        onClick = toStart,
                        colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
                    )
                }
            }
        }
    }
}
