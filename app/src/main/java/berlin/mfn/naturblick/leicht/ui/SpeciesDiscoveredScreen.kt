/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.toJavaLocalDate
import pl.allegro.finance.tradukisto.ValueConverters
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

fun germanCount(count: Int): String {
    return if(count < 10) {
        if(count == 1) {
            "erste"
        } else if(count == 3) {
            "dritte"
        } else if(count == 7) {
            "siebte"
        } else if(count == 8) {
            "achte"
        } else {
            "${ValueConverters.GERMAN_INTEGER.asWords(count)}te"
        }
    } else {
        "${ValueConverters.GERMAN_INTEGER.asWords(count)}ste"
    }
}

fun discovered(s: Species): String {
    return "Du hast ${s.indefiniteArticleAccusative} ${s.name} entdeckt."
}

fun fieldbook(s: Species, count: Int): AnnotatedString {
    return buildAnnotatedString {
        appendLine("Das ist deine ${germanCount(count)} Entdeckung.")
        appendLine("${s.article.replaceFirstChar { it.uppercase() }} ${s.name} ist jetzt in")
        append("deinem Natur-Buch gespeichert.")
    }
}

@Composable
fun Content(
    s: Species, count: Int, onReturn: () -> Unit, onUndo: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
        Column {
            Headline(
                text = discovered(s)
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
    viewModel: SpeciesViewModel,
    ttsModel: TTSViewModel,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    val count by viewModel.obsCount.collectAsState(initial = null)
    species?.let { s ->
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = edgePadding, vertical = defaultPadding),
            verticalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                TTSButton(buildString {
                    appendLine(discovered(s))
                    appendLine(fieldbook(s, count ?: 0))
                    appendLine("Willst du weiter machen? Dann drücke den grünen Knopf.")
                    append("Hast du ${s.articleAccusative} ${s.name} doch nicht entdeckt? Dann drücke den grauen Knopf.")
                }, ttsModel)
            }
            Card {
                DefaultLayout(
                    modifier = Modifier.padding(defaultPadding),
                    leftImage = s.imagePan,
                    leftImageDescription = s.name
                ) {
                    Content(s, count ?: 0, onReturn, onUndo)
                }
            }

        }
    }
}
