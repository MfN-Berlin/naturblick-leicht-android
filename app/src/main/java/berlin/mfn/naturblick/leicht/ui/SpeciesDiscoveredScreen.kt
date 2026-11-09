/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.data.SpeciesEntry
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.util.capitalized
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.flow.map
import pl.allegro.finance.tradukisto.ValueConverters

fun germanCount(count: Int): String {
    return if (count < 20) {
        if (count == 1) {
            "erste"
        } else if (count == 3) {
            "dritte"
        } else if (count == 7) {
            "siebte"
        } else if (count == 8) {
            "achte"
        } else {
            "${ValueConverters.GERMAN_INTEGER.asWords(count)}te"
        }
    } else {
        "${ValueConverters.GERMAN_INTEGER.asWords(count)}ste"
    }
}

fun discovered(s: SpeciesEntry): String {
    return "Du hast ${s.indefiniteArticleAccusative} ${s.name} entdeckt."
}

fun nThDiscovery(n: Int): String {
    return "Das ist deine $n. Entdeckung."
}

fun fieldbook(s: SpeciesEntry, count: Int): AnnotatedString {
    return buildAnnotatedString {
        appendLine("${s.article.capitalized()} ${s.name} ist jetzt in")
        append("deinem Natur-Buch gespeichert.")
    }
}

@Composable
fun Content(
    s: SpeciesEntry,
    count: Int,
    total: Int,
    layoutConfig: LayoutConfig,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)) {
        Column(
            verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)
        ) {
            Headline(
                text = nThDiscovery(total)
            )
            BodyText(text = fieldbook(s, count))
        }
        TwoButtons(
            "Weiter machen",
            R.drawable.eye,
            onReturn,
            "Doch nicht entdeckt",
            R.drawable.reset,
            onUndo
        )
    }
}

@Composable
fun SpeciesDiscoveredScreen(
    speciesId: Int,
    viewModel: FieldbookViewModel,
    ttsModel: TTSViewModel,
    currentSeason: Season,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    val species = speciesList.find { it.id == speciesId }!!
    val count by viewModel.obsCount(currentSeason).collectAsState(initial = null)
    val countTotal by viewModel.obsCount().collectAsState(initial = null)
    val layoutConfig = LocalLayoutConfig.current
    Box(contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(
                    horizontal = layoutConfig.edgePadding,
                    vertical = layoutConfig.defaultPadding
                ),
            verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)
        ) {
            DefaultHeaderLayout(
                iconId = R.drawable.star_filled,
                ttsModel = ttsModel,
                title = "Entdecken",
                tts = buildString {
                    appendLine(discovered(species))
                    appendLine("Das ist deine ${germanCount(count ?: 0)} Entdeckung.")
                    appendLine(fieldbook(species, count ?: 0))
                    appendLine("Willst du weiter machen? Dann drücke den grünen Knopf.")
                    append("Hast du ${species.articleAccusative} ${species.name} doch nicht entdeckt? Dann drücke den grauen Knopf.")
                },
                iconTint = Color.Unspecified
            )
            Card {
                DefaultLayout(
                    modifier = Modifier.padding(layoutConfig.defaultPadding),
                    image = species.images.first(),
                    ttsModel = ttsModel
                ) {
                    Content(species, count ?: 0, countTotal ?: 0, layoutConfig, onReturn, onUndo)
                }
            }
        }
        Confetti()
    }
}
