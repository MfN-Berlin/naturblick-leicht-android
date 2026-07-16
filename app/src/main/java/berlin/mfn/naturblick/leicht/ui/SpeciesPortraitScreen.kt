/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import android.content.res.Configuration.ORIENTATION_PORTRAIT
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.buttonTextSize
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.portraitGradient
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel


const val tip = "Tipp"

fun didYouDiscover(article: String, name: String): String {
    return "Hast du $article $name entdeckt?"
}

@Composable
fun PortraitContent(
    orientation: Int,
    s: Species,
    onSpeciesDiscovered: (Species) -> Unit,
    back: () -> Unit
) {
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
    YellowCard(R.drawable.bulb) {
        Text(
            text = tip,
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
    Text(
        text = didYouDiscover(s.articleAccusative, s.name),
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start
    )
    Row(
        horizontalArrangement = if (orientation == ORIENTATION_LANDSCAPE) Arrangement.Center else Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            contentPadding = ButtonDefaults.MediumContentPadding,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton),
            onClick = {
                onSpeciesDiscovered(s)
            }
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
fun PortraitPortrait(s: Species, onSpeciesDiscovered: (Species) -> Unit, back: () -> Unit) {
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
                PortraitContent(ORIENTATION_PORTRAIT, s, onSpeciesDiscovered, back)
            }
        }
    }
}

@Composable
fun LandscapePortrait(s: Species, onSpeciesDiscovered: (Species) -> Unit, back: () -> Unit) {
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
                PortraitContent(ORIENTATION_LANDSCAPE, s, onSpeciesDiscovered, back)
            }
        }

    }
}

@Composable
fun Portrait(
    orientation: Int,
    s: Species,
    onSpeciesDiscovered: (Species) -> Unit,
    back: () -> Unit
) {
    if (orientation == ORIENTATION_LANDSCAPE) {
        LandscapePortrait(s, onSpeciesDiscovered, back)
    } else {
        PortraitPortrait(s, onSpeciesDiscovered, back)
    }
}

@Composable
fun SpeciesPortraitScreen(
    speciesId: Int,
    viewModel: SpeciesViewModel,
    ttsModel: TTSViewModel,
    onSpeciesDiscovered: (Species) -> Unit,
    onBack: () -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    species?.let { s ->
        Column(
            verticalArrangement = Arrangement.spacedBy(defaultPadding),
            modifier = Modifier
                .background(portraitGradient)
                .padding(horizontal = edgePadding, vertical = defaultPadding)
                .fillMaxSize()
        ) {
            val rowModifier =
                if (orientation == ORIENTATION_LANDSCAPE) Modifier.padding(horizontal = halfPadding) else Modifier
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = rowModifier.fillMaxWidth()
            ) {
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
                TTSButton(buildString {
                    append(s.name)
                    append("\n")
                    append(s.description)
                    append("\n")
                    append(tip)
                    append("\n")
                    append(s.tip)
                    append(didYouDiscover(s.articleAccusative, s.name))
                }, ttsModel)
            }
            Portrait(orientation, s, onSpeciesDiscovered, back = onBack)
        }
    }
}
