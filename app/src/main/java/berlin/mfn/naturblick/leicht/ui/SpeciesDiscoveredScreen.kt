/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.gray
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
    orientation: Int, s: Species, date: LocalDate, onReturn: () -> Unit, onUndo: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
        Headline(
            text = "Neue Entdeckung"
        )
        BodyText(text = discovered(s))
        YellowCard(R.drawable.calendar) {
            Headline(
                text = whenDiscovered,
                style = MaterialTheme.typography.headlineSmall
            )
            BodyText(text = dateToText(date))
        }
        Row(
            horizontalArrangement = if (orientation == ORIENTATION_LANDSCAPE) Arrangement.Center else Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                "Mehr entdecken",
                R.drawable.eye,
                onReturn,
                ButtonDefaults.buttonColors(containerColor = customColorButton)
            )
            Spacer(modifier = Modifier.width(defaultPadding))
            IconButton(
                "Doch nicht entdeckt",
                R.drawable.reset,
                onUndo,
                colors = ButtonDefaults.buttonColors(containerColor = gray)
            )
        }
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
    val orientation = LocalConfiguration.current.orientation
    species?.let { s ->
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            val rowModifier =
                if (orientation == ORIENTATION_LANDSCAPE) Modifier.padding(horizontal = halfPadding) else Modifier
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = rowModifier
                    .fillMaxWidth()
                    .padding(horizontal = edgePadding)
            ) {
                TTSButton(buildString {
                    append(discovered(s))
                    append("\n")
                    append(whenDiscovered)
                    append("\n")
                    append(dateToText(date))
                }, ttsModel)
            }
            Card(modifier = Modifier.padding(horizontal = edgePadding, vertical = defaultPadding)) {
                DefaultLayout(orientation, modifier = Modifier.padding(defaultPadding), left = {
                    Image(
                        painterResource(s.image),
                        contentDescription = s.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.medium)
                            .aspectRatio(1f),

                        )
                }, right = {
                    Content(orientation, s, date, onReturn, onUndo)
                })
            }

        }
    }
}
