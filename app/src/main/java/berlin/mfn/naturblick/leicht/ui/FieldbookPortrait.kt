/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel

@Composable
fun FieldbookPortrait(
    fieldbookViewModel: FieldbookViewModel,
    speciesViewModel: SpeciesViewModel,
    speciesId: Int
) {
    val observations by fieldbookViewModel.observations.collectAsState(initial = emptyList())
    val observation = observations.firstOrNull { it.speciesId == speciesId }
    val species by speciesViewModel.getSpecies(speciesId).collectAsState(initial = null)

    val orientation = LocalConfiguration.current.orientation

    species?.let { s ->
        Column {
            Row {
                Icon(
                    painter = painterResource(R.drawable.star_filled),
                    contentDescription = "",
                    tint = Color.Unspecified
                )
                Text(s.name)
            }
            Row {
                Image(
                    painterResource(s.image),
                    contentDescription = s.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(MaterialTheme.shapes.medium)
                        .weight(1f, fill = false)
                )
                Column {
                    Text("Info")
                    Text(s.description)
                    Text("Wann entdeckt?")
                    observation?.let {
                        Text("Wann entdeckt?")
                        Text(dateToText(it.date))
                    }
                    Row {
                        IconButton("Mein Naturbuch", R.drawable.reset, onClick = {})
                        Spacer(modifier = Modifier.width(defaultPadding))
                        IconButton("Doch nicht entdeckt", R.drawable.reset, onClick = {})
                    }

                }
            }

        }
    }
}