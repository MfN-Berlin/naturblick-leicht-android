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
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.springGradient
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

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
        text = buildAnnotatedString {
            append("Super du hast ${s.articleAccusative} ${s.name} entdeckt.\n")
            append("${s.article.replaceFirstChar { it.uppercase() }} ${s.name} ist jetzt in\n")
            append("deinem Natur-Buch gespeichert.\n")
        }, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Start
    )
    YellowCard(R.drawable.calendar) {
        Text(
            text = "Wann entdeckt?",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )
        Text(
            text = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)
                .format(date.toJavaLocalDate()),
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
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    val orientation = LocalConfiguration.current.orientation
    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = Modifier
            .background(springGradient)
            .padding(defaultPadding)
            .fillMaxSize()
    ) {
        if (orientation == ORIENTATION_LANDSCAPE) {
            Row(horizontalArrangement = Arrangement.spacedBy(defaultPadding)) {
                species?.let { s ->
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
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
                species?.let { s ->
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
