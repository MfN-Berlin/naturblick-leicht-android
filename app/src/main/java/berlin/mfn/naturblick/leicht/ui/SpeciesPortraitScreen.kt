/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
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
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.capitalized
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel


const val tip = "Tipp"

fun didYouDiscover(articleAccusative: String, name: String): String {
    return "Hast du $articleAccusative $name entdeckt?"
}


@Composable
fun PortraitContent(
    s: Species, onSpeciesDiscovered: (Species) -> Unit, back: () -> Unit
) {
    var isPlaying by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(defaultPadding)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(halfPadding)
        ) {
            Headline(
                text = "${s.article.capitalized()} ${s.name}"
            )
            BodyText(text = s.description)
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(halfPadding)
        ) {
            Headline(
                text = tip, style = MaterialTheme.typography.headlineSmall
            )
            BodyText(text = s.tip)
        }
        AudioButton(isPlaying, s) { playing ->
            isPlaying = playing
        }
        BodyText(
            text = didYouDiscover(s.articleAccusative, s.name), fontWeight = FontWeight.Bold
        )
        TwoButtons(
            "Ja, entdeckt.",
            R.drawable.smile,
            { onSpeciesDiscovered(s) },
            "Nein, noch nicht.",
            R.drawable.cross,
            back
        )
    }
}


@Composable
fun SpeciesPortraitScreen(
    speciesId: Int,
    viewModel: SpeciesViewModel,
    ttsModel: TTSViewModel,
    onSpeciesDiscovered: (Species) -> Unit,
    onBack: () -> Unit
) {
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    species?.let { s ->
        Column(
            verticalArrangement = Arrangement.spacedBy(defaultPadding),
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = edgePadding, vertical = defaultPadding)
                .fillMaxSize()
        ) {
            DefaultHeaderLayout(
                iconId = R.drawable.bird24, ttsModel = ttsModel, tts = buildString {
                    appendLine("${s.article} ${s.name}" )
                    appendLine(s.description)
                    appendLine(tip)
                    appendLine(s.tip)
                    if (s.audioAssetName != null) {
                        appendLine("Drücke auf den blauen Knopf und höre dir ${s.articleAccusative} ${s.name} an")
                    }
                    appendLine(didYouDiscover(s.articleAccusative, s.name))
                    append("Dann drücke den grünen Knopf.\n")
                    append("Möchtest du andere Tiere oder Pflanzen entdecken? Dann drücke den grauen Knopf.")
                },
                title = "Entdecken"
            )
            Card {
                DefaultLayout(
                    modifier = Modifier.padding(defaultPadding),
                    leftImage = s.imagePan, leftImageCopyright = s.imageCopyright
                ) {
                    PortraitContent(s, onSpeciesDiscovered, onBack)
                }
            }
        }
    }
}
