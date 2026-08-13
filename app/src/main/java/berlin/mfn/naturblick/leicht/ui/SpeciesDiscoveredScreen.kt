/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

const val whenDiscovered = "Wann entdeckt?"
fun discovered(s: Species): AnnotatedString {
    return buildAnnotatedString {
        append("Super, du hast ${s.articleAccusative} ${s.name} entdeckt.\n")
        append("${s.article.replaceFirstChar { it.uppercase() }} ${s.name} ist jetzt in\n")
        append("deinem Natur-Buch gespeichert.\n")
    }
}

fun dateToText(date: LocalDate): String {
    return DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)
        .format(date.toJavaLocalDate())
}

@Composable
fun Content(
    s: Species, date: LocalDate, onReturn: () -> Unit, onUndo: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
        Column {
            Headline(
                text = "Neue Entdeckung"
            )
            BodyText(text = discovered(s))
        }
        Column {
            Headline(
                text = whenDiscovered,
                style = MaterialTheme.typography.headlineSmall
            )
            BodyText(text = dateToText(date))
        }
        TwoButtons(
            "Mehr entdecken",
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
    date: LocalDate,
    viewModel: SpeciesViewModel,
    ttsModel: TTSViewModel,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    species?.let { s ->
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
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
                    appendLine(whenDiscovered)
                    appendLine(dateToText(date))
                    appendLine("Möchtest du mehr Tiere und Pflanzen entdecken? Dann drücke den grünen Knopf.")
                    append("Hast du ${s.articleAccusative} ${s.name} doch nicht entdeckt? Dann drücke den grauen Knopf.")
                }, ttsModel)
            }
            Card {
                DefaultLayout(
                    modifier = Modifier.padding(defaultPadding),
                    leftImage = s.imagePan,
                    leftImageDescription = s.name
                ) {
                    Content(s, date, onReturn, onUndo)
                }
            }

        }
    }
}
