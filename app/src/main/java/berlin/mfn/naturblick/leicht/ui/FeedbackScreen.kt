/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.core.net.toUri
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesImage
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.sleep100
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val feedbackHeadline = "Deine Meinung"
const val expertsHeadline = "Für Fachkräfte und Begleit-Personen"
const val feedbackMailSubject = "Meine Meinung zum Entdeckerspiel Naturblick"
const val surveyUrl = "https://survey.lamapoll.de/Feedback-Entdeckerspiel-Naturblick"

val feedbackTexts = listOf("Wie findest du die App?", "Was gefällt dir?", "Was ist schwierig?", "Was sollen wir besser machen?")

val expertsTexts = listOf(
    "Nutzt du die App mit einer Person oder einer Gruppe?",
    "Dann nimm an unserer kurzen Umfrage teil.",
    "Mit Ihrer Teilnahme unterstützen Sie unsere Forschung am Museum für Naturkunde Berlin."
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
    val uriHandler = LocalUriHandler.current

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
            title = feedbackHeadline,
            tts = buildString {
                appendLine(feedbackHeadline)
                feedbackTexts.forEach {
                    appendLine(it)
                }
                appendLine("Schreibe uns eine Email.")
                appendLine("Drücke dafür auf den ersten blauen Knopf.")
                appendLine(expertsHeadline)
                expertsTexts.forEach {
                    appendLine(it)
                }
                appendLine("Drücke dafür auf den zweiten blauen Knopf.")
                append("Möchtest du zurück zur Startseite?")
                append("Dann drücke den grünen Knopf.")
            }
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            DefaultLayout(
                modifier = Modifier.padding(layoutConfig.defaultPadding),
                images = listOf(feedbackImage),
                ttsModel = ttsModel
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)) {
                    Section(spacing = layoutConfig.defaultPadding, horizontalAlignment = Alignment.Start) {
                        TextBlock(
                            textBlock {
                                feedbackTexts.forEach {
                                    line(it)
                                }
                            })

                        IconButton(
                            "E-Mail schreiben",
                            R.drawable.mail,
                            onClick = { uriHandler.openUri(feedbackMailUrl(feedbackMailSubject)) },
                            modifier = Modifier.align(Alignment.CenterHorizontally),
                            colors = buttonColors(containerColor = sleep100)
                        )
                    }

                    Section(spacing = layoutConfig.defaultPadding) {
                        TextBlock(
                            textBlock(subtitle = expertsHeadline) {
                                expertsTexts.forEach {
                                    line(it)
                                }
                            }
                        )
                        IconButton(
                            "Zur Umfrage",
                            R.drawable.feedback,
                            onClick = { uriHandler.openUri(surveyUrl) },
                            modifier = Modifier.align(Alignment.CenterHorizontally),
                            colors = buttonColors(containerColor = sleep100)
                        )
                    }

                    Spacer(modifier = Modifier.height(layoutConfig.defaultPadding))
                    IconButton(
                        text = back,
                        resourceId = R.drawable.arrow_back_24px,
                        onClick = toStart,
                        colors = buttonColors(containerColor = customColorButton)
                    )
                }
            }
        }
    }
}
