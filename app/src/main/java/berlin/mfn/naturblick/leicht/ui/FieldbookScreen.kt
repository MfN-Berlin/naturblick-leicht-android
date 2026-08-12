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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconSize
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

val fieldbookTitle = "Mein Natur-Buch"
val fieldbookSubTitle = "Hier sind alle Tiere und Pflanzen, die du entdeckt hast"

val emptyFieldbookText = "Dein Natur-Buch ist noch leer."

val emptyFieldbookBody = buildAnnotatedString {
    append("Mach dich auf den Weg.\n")
    append("Fülle")
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        append(" dein Natur-Buch ")
    }
    append("mit Tieren und Pflanzen.\n")
    append("Jede")
    withStyle(
        style = SpanStyle(fontWeight = FontWeight.Black)
    ) {
        append(" Entdeckung ")
    }
    append("zählt.")
}

@Composable
fun EmptyFieldbookContent(modifier: Modifier = Modifier, onNavigateToSpeciesList: () -> Unit) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(halfPadding)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(
                    R.drawable.star
                ),
                contentDescription = "",
                tint = Color.Unspecified,
                modifier = Modifier.size(iconSize)
            )
            Headline(
                text = " $emptyFieldbookText",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        BodyText(emptyFieldbookBody)
        IconButton(
            "Gehe auf Entdeckungstour",
            R.drawable.bird24,
            onClick = onNavigateToSpeciesList,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}

@Composable
fun FieldbookScreen(
    viewModel: FieldbookViewModel,
    species: List<Species>,
    ttsModel: TTSViewModel,
    onNavigateToFieldbookPortrait: (Observation) -> Unit,
    onNavigateToSpeciesList: () -> Unit
) {
    val observations by viewModel.observations.collectAsState(emptyList())
    val orientation = LocalConfiguration.current.orientation

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = edgePadding, vertical = defaultPadding)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(defaultPadding),
    ) {
        val ttsText = if (observations.isNotEmpty()) {
            buildString {
                append(fieldbookTitle)
                append("\n")
                append(fieldbookSubTitle)
            }
        } else buildString {
            append(emptyFieldbookText)
            append("\n")
            append(emptyFieldbookBody)
        }
        DefaultHeaderLayout(
            iconId = R.drawable.fieldbook,
            ttsModel = ttsModel,
            title = fieldbookTitle,
            tts = ttsText,
            subtitle = fieldbookSubTitle
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            if (observations.isNotEmpty()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(
                        defaultPadding,
                        defaultPadding,
                        defaultPadding,
                        0.dp
                    )
                ) {
                    HeadlineSmall("Du hast bereits ")
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.star_filled),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier.size(48.dp)
                        )

                        Text(
                            text = "" + observations.size,
                            color = Color.Black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                    HeadlineSmall(if (observations.size == 1) " Tier oder Pflanze entdeckt" else " Tiere und Pflanzen entdeckt")
                }

                GridLayout(
                    orientation, Modifier.padding(defaultPadding), items =
                        observations.mapNotNull { obs ->
                            species.find { species -> species.id == obs.speciesId }
                                ?.let { species ->
                                    {
                                        SpeciesCard(species.copy(observedAt = null), light = true) {
                                            onNavigateToFieldbookPortrait(obs)
                                        }
                                    }
                                }
                        }
                )
            } else { // leeeres Naturbuch
                if (orientation == ORIENTATION_LANDSCAPE) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        EmptyFieldbookContent(
                            modifier = Modifier
                                .padding(defaultPadding)
                                .weight(1f),
                            onNavigateToSpeciesList

                        )
                        Image(
                            painter = painterResource(R.drawable.naturblick_torben_geeck),
                            contentDescription = "",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .padding(defaultPadding)
                                .clip(MaterialTheme.shapes.medium)
                                .aspectRatio(4f / 3f)
                                .weight(1f)
                        )
                    }
                } else {
                    Column {
                        Image(
                            painter = painterResource(R.drawable.naturblick_torben_geeck),
                            contentDescription = "",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .padding(defaultPadding)
                                .clip(MaterialTheme.shapes.medium)
                                .aspectRatio(4f / 3f)
                                .fillMaxWidth()
                        )
                        EmptyFieldbookContent(
                            modifier = Modifier
                                .padding(defaultPadding), onNavigateToSpeciesList
                        )
                    }

                }

            }
        }
    }
}

