/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.springGradient
import berlin.mfn.naturblick.leicht.ui.theme.white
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
    Text(
        text = "Neue Entdeckung",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start
    )
    Text(
        text = discovered(s),
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Start
    )
    YellowCard(R.drawable.calendar) {
        Text(
            text = whenDiscovered,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )
        Text(
            text = dateToText(date),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Start
        )
    }
    Row(
        horizontalArrangement = if (orientation == ORIENTATION_LANDSCAPE) Arrangement.Center else Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            contentPadding = ButtonDefaults.MediumContentPadding,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton),
            onClick = onReturn
        ) {
            Icon(
                painter = painterResource(R.drawable.eye),
                contentDescription = "",
                modifier = Modifier.size(ButtonDefaults.MediumIconSize)
            )
            Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
            Text("Mehr entdecken.", fontSize = buttonTextSize)
        }
        Spacer(modifier = Modifier.width(defaultPadding))
        Button(
            contentPadding = ButtonDefaults.MediumContentPadding,
            colors = ButtonDefaults.buttonColors(containerColor = white),
            onClick = onUndo
        ) {
            Icon(
                painter = painterResource(R.drawable.reset),
                contentDescription = "",
                modifier = Modifier.size(ButtonDefaults.MediumIconSize)
            )
            Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
            Text(
                "Doch nicht entdeckt.", fontSize = buttonTextSize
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
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .background(springGradient)
            .padding(vertical = defaultPadding, horizontal = edgePadding)
            .fillMaxSize()
    ) {
        species?.let { s ->
            Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
                val rowModifier =
                    if (orientation == ORIENTATION_LANDSCAPE) Modifier.padding(horizontal = halfPadding) else Modifier
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = rowModifier
                        .fillMaxWidth()
                ) {
                    TTSButton(buildString {
                        append(discovered(s))
                        append("\n")
                        append(whenDiscovered)
                        append("\n")
                        append(dateToText(date))
                    }, ttsModel)
                }
                if (orientation == ORIENTATION_LANDSCAPE) {
                    Row(horizontalArrangement = Arrangement.spacedBy(defaultPadding)) {
                        Image(
                            painterResource(s.image),
                            contentDescription = s.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .clip(MaterialTheme.shapes.medium)
                                .weight(1f, fill = false)
                        )
                        Column(
                            verticalArrangement = Arrangement.spacedBy(defaultPadding),
                            modifier = Modifier.weight(1f)
                        ) {
                            Content(orientation, s, date, onReturn, onUndo)
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(defaultPadding),
                        modifier = Modifier.padding(horizontal = halfPadding)
                    ) {
                        Image(
                            painterResource(s.image),
                            contentDescription = s.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .clip(MaterialTheme.shapes.medium)
                                .weight(1f, fill = false)
                        )
                        Column(
                            verticalArrangement = Arrangement.spacedBy(defaultPadding),
                            modifier = Modifier.weight(1f)
                        ) {
                            Content(orientation, s, date, onReturn, onUndo)
                        }
                    }
                }
            }
        }
    }
}
