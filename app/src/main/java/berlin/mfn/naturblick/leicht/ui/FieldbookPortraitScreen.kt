/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.text.format.DateUtils
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.capitalized
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.fieldbookNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atTime
import kotlinx.datetime.toInstant
import java.time.ZoneId


const val whenDiscovered = "Wann entdeckt?"
fun dateToText(date: LocalDate): String {
    return DateUtils.getRelativeTimeSpanString(
        date.atTime(0, 0).toInstant(TimeZone.of(ZoneId.systemDefault().id)).toEpochMilliseconds(),
        System.currentTimeMillis(),
        DateUtils.DAY_IN_MILLIS
    ).toString()
}

@Composable
fun FieldbookPortraitScreen(
    fieldbookViewModel: FieldbookViewModel,
    speciesViewModel: SpeciesViewModel,
    ttsModel: TTSViewModel,
    speciesId: Int,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    val observation by fieldbookViewModel
        .getObservation(speciesId)
        .collectAsState(initial = null)
    val species by speciesViewModel.getSpecies(speciesId).collectAsState(initial = null)

    species?.let { species ->
        Surface(
            color = MaterialTheme.colorScheme.tertiaryContainer,
            modifier = Modifier.fillMaxHeight()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(defaultPadding),
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .padding(horizontal = edgePadding, vertical = defaultPadding),
            ) {
                DefaultHeaderLayout(
                    iconId = R.drawable.star_filled,
                    ttsModel = ttsModel,
                    tts = buildString {
                        appendLine(species.name)
                        appendLine(species.description)
                        if (species.audioAssetName != null) {
                            appendLine("Drücke auf den blauen Knopf und höre dir ${species.articleAccusative} ${species.name} an")
                        }
                        observation?.let {
                            append(whenDiscovered)
                            appendLine(dateToText(it.date.date))
                        }
                        appendLine("Möchtest du zurück zu deinem Natur-Buch? Dann drücke den grünen Knopf.")
                        append("Hast du ${species.articleAccusative} ${species.name} doch nicht entdeckt? Dann drücke den grauen Knopf.")
                    },
                    title = fieldbookNavTitle,
                    iconTint = signalDarkFun
                )
                DefaultLayout(
                    leftImage = species.imagePan, leftImageCopyright = species.imageCopyright
                ) {
                    Content(species, observation, onReturn, onUndo)
                }
            }
        }
    }
}


@Composable
private fun Content(
    species: Species,
    observation: Observation?,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    var isPlaying by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
        Div("${species.article.capitalized()} ${species.name}", species.description)
        AudioButton(isPlaying, species) { playing ->
            isPlaying = playing
        }
        observation?.let {
            Column(verticalArrangement = Arrangement.spacedBy(halfPadding)) {
                Headline(text = "Wann entdeckt?")
                BodyText(text = dateToText(it.date.date))
            }
        }
        TwoButtons(
            fieldbookNavTitle,
            R.drawable.arrow_back_24px,
            onReturn,
            "Doch nicht entdeckt",
            R.drawable.reset,
            onUndo
        )
    }
}