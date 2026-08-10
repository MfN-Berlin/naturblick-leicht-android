/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.gray
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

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

    val orientation = LocalConfiguration.current.orientation

    species?.let { species ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = defaultPadding)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.star_filled),
                    contentDescription = "",
                    tint = Color.Unspecified
                )
                Spacer(modifier = Modifier.width(8.dp))
                Headline(text = species.name, modifier = Modifier.weight(1f))
                TTSButton(species.name + "\n" + species.description, ttsModel)
            }
            DefaultLayout(orientation, modifier = Modifier.padding(defaultPadding), left = {
                Image(
                    painterResource(species.image),
                    contentDescription = species.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.medium)
                        .aspectRatio(1f)
                )
            }, right = {
                Content(species, observation, orientation, onReturn, onUndo)
            })
        }
    }
}

@Composable
fun DefaultLayout(
    orientation: Int,
    modifier: Modifier = Modifier,
    left: @Composable () -> Unit,
    right: @Composable () -> Unit
) {
    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(
            modifier = modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f, fill = false)
            ) {
                left()
            }
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                right()
            }
        }
    } else {
        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(defaultPadding)
        ) {
            left()
            Column {
                right()
            }
        }
    }
}

@Composable
private fun Content(
    species: Species,
    observation: Observation?,
    orientation: Int,
    onReturn: () -> Unit,
    onUndo: () -> Unit
) {
    Headline(text = "Info")
    BodyText(text = species.description)
    Spacer(modifier = Modifier.height(defaultPadding))
    observation?.let {
        Headline(text = "Wann entdeckt?")
        BodyText(text = dateToText(it.date))
    }
    Spacer(modifier = Modifier.height(defaultPadding))

    if (orientation == ORIENTATION_LANDSCAPE) {
        Row(horizontalArrangement = Arrangement.spacedBy(defaultPadding)) {
            Buttons(onReturn, onUndo)
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(defaultPadding)) {
            Buttons(onReturn, onUndo)
        }
    }
}

@Composable
private fun Buttons(onReturn: () -> Unit, onUndo: () -> Unit) {
    IconButton(
        "Mein Naturbuch",
        R.drawable.arrow_back_24px,
        onClick = onReturn,
        colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
    )
    IconButton(
        "Doch nicht entdeckt", R.drawable.reset, onClick = onUndo,
        colors = ButtonDefaults.buttonColors(containerColor = gray)
    )
}