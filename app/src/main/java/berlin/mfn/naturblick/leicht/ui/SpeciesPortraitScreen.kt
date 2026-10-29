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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesEntry
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.util.capitalized
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel


const val tip = "Tipp"

fun didYouDiscover(articleAccusative: String, name: String): String {
    return "Hast du $articleAccusative $name entdeckt?"
}


@Composable
fun PortraitContent(
    s: SpeciesEntry,
    onSpeciesDiscovered: (Int) -> Unit,
    back: () -> Unit,
    layoutConfig: LayoutConfig,
    ttsModel: TTSViewModel
) {
    var isPlaying by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)
        ) {
            Headline(
                text = "${s.article.capitalized()} ${s.name}"
            )
            s.description.forEach { s ->
               EasyText(s)
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)
        ) {
            Headline(
                text = tip, style = MaterialTheme.typography.headlineSmall
            )
            s.tip.forEach { s ->
                EasyText(text = AnnotatedString(s))
            }
        }
        AudioButton(isPlaying, s) { playing ->
            isPlaying = playing
        }
        val leftImages = s.images.drop(1)
        if (leftImages.isNotEmpty()) {
            Headline(text = "Mehr Bilder", style = MaterialTheme.typography.headlineSmall)
            ImageGallery(leftImages, ttsModel)
        }
        BodyText(
            text = didYouDiscover(s.articleAccusative, s.name), fontWeight = FontWeight.Bold
        )
        TwoButtons(
            "Ja, entdeckt.",
            R.drawable.smile,
            { onSpeciesDiscovered(s.id) },
            "Nein, noch nicht.",
            R.drawable.cross,
            back
        )
    }
}


@Composable
fun SpeciesPortraitScreen(
    speciesId: Int,
    ttsModel: TTSViewModel,
    onSpeciesDiscovered: (Int) -> Unit,
    onBack: () -> Unit
) {
    val species = speciesList.find { it.id == speciesId }!!
    val layoutConfig = LocalLayoutConfig.current
    Column(
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding)
            .fillMaxSize()
    ) {
        DefaultHeaderLayout(
            iconId = R.drawable.bird24, ttsModel = ttsModel, tts = buildString {
                appendLine("${species.article} ${species.name}")
                appendLine(species.description)
                appendLine(tip)
                appendLine(species.tip)
                if (species.audioAsset != null) {
                    appendLine("Drücke auf den blauen Knopf und höre dir ${species.articleAccusative} ${species.name} an")
                }
                appendLine(didYouDiscover(species.articleAccusative, species.name))
                append("Dann drücke den grünen Knopf.\n")
                append("Möchtest du andere Tiere oder Pflanzen entdecken? Dann drücke den grauen Knopf.")
            },
            title = "Entdecken"
        )
        Card {
            DefaultLayout(
                modifier = Modifier.padding(layoutConfig.defaultPadding),
                image = species.images.first(),
                ttsModel = ttsModel
            ) {
                PortraitContent(species, onSpeciesDiscovered, onBack, layoutConfig, ttsModel)
            }
        }
    }
}
