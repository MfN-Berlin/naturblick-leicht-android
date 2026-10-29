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
import androidx.compose.ui.graphics.Color
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesEntry
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.fieldbookNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.util.capitalized
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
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
    ttsModel: TTSViewModel,
    speciesId: Int,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    val observation by fieldbookViewModel
        .getObservation(speciesId)
        .collectAsState(initial = null)
    val species = speciesList.find { it.id == speciesId }!!
    val layoutConfig = LocalLayoutConfig.current

    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer,
        modifier = Modifier.fillMaxHeight()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(
                    horizontal = layoutConfig.edgePadding,
                    vertical = layoutConfig.defaultPadding
                ),
        ) {
            DefaultHeaderLayout(
                iconId = R.drawable.star_filled,
                ttsModel = ttsModel,
                tts = buildString {
                    appendLine(species.name)
                    appendLine(species.description)
                    if (species.audioAsset != null) {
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
                iconTint = Color.Unspecified
            )
            DefaultLayout(
                image = species.images.first(),
                ttsModel = ttsModel,
                isOnCard = false
            ) {
                Content(species, observation, layoutConfig, ttsModel, onReturn, onUndo)
            }
        }
    }
}


@Composable
private fun Content(
    species: SpeciesEntry,
    observation: Observation?,
    layoutConfig: LayoutConfig,
    ttsModel: TTSViewModel,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    var isPlaying by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding)) {
        Div("${species.article.capitalized()} ${species.name}", species.description, layoutConfig)
        AudioButton(isPlaying, species) { playing ->
            isPlaying = playing
        }
        val leftImages = species.images.drop(1)
        if (leftImages.isNotEmpty()) {
            Headline(text = "Mehr Bilder", style = MaterialTheme.typography.headlineSmall)
            ImageGallery(leftImages, ttsModel, isOnCard = false)
        }
        observation?.let {
            Column(verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)) {
                Headline(text = "Wann entdeckt?")
                BodyText(text = dateToText(it.date.date))
            }
        }
        TwoButtons(
            "Zurück",
            R.drawable.arrow_back_24px,
            onReturn,
            "Doch nicht entdeckt",
            R.drawable.reset,
            onUndo
        )
    }
}