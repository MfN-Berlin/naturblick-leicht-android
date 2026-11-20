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
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

const val feedbackTitle = "Rückmeldung"

private const val feedbackQuestion = "Du möchtest uns eine Rückmeldung geben?"
private const val feedbackMailIntro = "Dann schreib uns gerne eine Email an"
private const val feedbackMail = "naturblick@mfn.berlin"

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
                appendLine(feedbackQuestion)
                append("$feedbackMailIntro $feedbackMail")
            }
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(layoutConfig.defaultPadding),
                verticalArrangement = Arrangement.spacedBy(layoutConfig.doublePadding)
            ) {
                EasyText(
                    buildAnnotatedString {
                        appendLine(feedbackQuestion)
                        append("$feedbackMailIntro ")
                        withLink(
                            LinkAnnotation.Url(
                                feedbackMailUrl(),
                                TextLinkStyles(
                                    SpanStyle(
                                        color = LocalContentColor.current,
                                        textDecoration = TextDecoration.Underline
                                    )
                                )
                            )
                        ) {
                            append(feedbackMail)
                        }
                    }
                )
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
