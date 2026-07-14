/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.customColorTip
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.portraitGradient
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import kotlinx.coroutines.launch


@Composable
fun PortraitContent(s: Species, seen: () -> Unit, back: () -> Unit) {
    Text(
        text = s.name,
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start
    )
    Text(
        text = s.description,
        style = MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Start
    )
    Card(
        colors = CardDefaults.cardColors(containerColor = customColorTip),
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(halfPadding),
            modifier = Modifier.padding(halfPadding)
        ) {
            Icon(
                painter = painterResource(R.drawable.bulb),
                contentDescription = "Tipp"
            )
            Column {
                Text(
                    text = "Tipp",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Start
                )
                Text(
                    text = s.tip,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Start
                )
            }
        }
    }
    Text(
        text = "Hast du ${s.article} ${s.name} entdeckt?",
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start
    )
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            contentPadding = ButtonDefaults.MediumContentPadding,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton),
            onClick = seen
        ) {
            Icon(
                painter = painterResource(R.drawable.smile),
                contentDescription = "",
                modifier = Modifier.size(ButtonDefaults.MediumIconSize)
            )
            Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
            Text("Ja, entdeckt.", fontSize = buttonTextSize)
        }
        Spacer(modifier = Modifier.width(defaultPadding))
        Button(
            contentPadding = ButtonDefaults.MediumContentPadding,
            colors = ButtonDefaults.buttonColors(containerColor = white),
            onClick = back
        ) {
            Icon(
                painter = painterResource(R.drawable.cross),
                contentDescription = "",
                modifier = Modifier.size(ButtonDefaults.MediumIconSize)
            )
            Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
            Text("Nein, noch nicht.", fontSize = buttonTextSize)
        }

    }
}

@Composable
fun PortraitPortrait(s: Species, seen: () -> Unit, back: () -> Unit) {
    Card(modifier = Modifier.padding(horizontal = halfPadding)) {
        Column {
            Image(
                painterResource(s.image),
                contentDescription = s.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.weight(1f, fill = false)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(halfPadding),
                modifier = Modifier
                    .weight(1f)
                    .padding(defaultPadding)
            ) {
                PortraitContent(s, seen, back)
            }
        }

    }
}

@Composable
fun LandscapePortrait(s: Species, seen: () -> Unit, back: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row {
            Image(
                painterResource(s.image),
                contentDescription = s.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.weight(1f, fill = false)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(halfPadding),
                modifier = Modifier
                    .weight(1f)
                    .padding(defaultPadding)
            ) {
                PortraitContent(s, seen, back)
            }
        }

    }
}

@Composable
fun Portrait(orientation: Int, s: Species, seen: () -> Unit, back: () -> Unit) {
    if (orientation == ORIENTATION_LANDSCAPE) {
        LandscapePortrait(s, seen, back)
    } else {
        PortraitPortrait(s, seen, back)
    }
}

@Composable
fun SpeciesPortraitScreen(speciesId: Int, viewModel: SpeciesViewModel, onBack: () -> Unit) {
    val orientation = LocalConfiguration.current.orientation
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    species?.let { s ->
        Column(
            verticalArrangement = Arrangement.spacedBy(defaultPadding),
            modifier = Modifier
                .background(portraitGradient)
                .padding(horizontal = edgePadding, vertical = defaultPadding)
                .fillMaxSize()
        ) {
            Row(modifier = if (orientation == ORIENTATION_LANDSCAPE) Modifier.padding(horizontal = halfPadding) else Modifier) {
                FilledTonalButton(
                    shape = ButtonDefaults.squareShape,
                    contentPadding = ButtonDefaults.MediumContentPadding,
                    onClick = {
                        onBack()
                    }) {
                    Icon(
                        Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = "",
                        modifier = Modifier.size(ButtonDefaults.MediumIconSize)
                    )
                    Spacer(modifier = Modifier.width(ButtonDefaults.MediumIconSpacing))
                    Text("Zurück", fontSize = buttonTextSize)
                }
            }
            Portrait(orientation, s, seen = {
                scope.launch {
                    FieldbookDb.db(context).fieldbook()
                        .insertObservation(
                            Observation(speciesId)
                        )
                }
            }, back = onBack)
        }
    }
}
