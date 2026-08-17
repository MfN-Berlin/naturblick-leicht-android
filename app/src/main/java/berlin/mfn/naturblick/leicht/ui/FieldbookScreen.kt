/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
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
import berlin.mfn.naturblick.leicht.ui.theme.fieldbookAvatar
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconSize
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import kotlinx.coroutines.flow.merge
import java.util.Locale

val fieldbookTitle = "Natur-Buch"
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

const val youAlready = "Du hast bereits "
fun animalsAndPlants(count: Int): String {
    return if (count == 1) " Tier oder Pflanze entdeckt" else " Tiere und Pflanzen entdeckt"
}

fun observation(species: Species, count: Int): String {
    return buildString {
        appendLine("Deine ${germanCount(count)} Entdeckung.")
        append(
            species.indefiniteArticle.replaceFirstChar {
                if (it.isLowerCase()) it.titlecase(
                    Locale.GERMAN
                ) else it.toString()
            })
        append(" ${species.name}.")
    }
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
                contentDescription = null,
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
    val observationsOpt by viewModel.observations.collectAsState(null)
    val orientation = LocalConfiguration.current.orientation
    observationsOpt?.let { observations ->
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
                    appendLine(fieldbookTitle)
                    appendLine(fieldbookSubTitle)
                    append(youAlready)
                    append(observations.size)
                    appendLine(animalsAndPlants(observations.size))
                    observations.forEachIndexed { count, obs ->
                        species.find { species -> species.id == obs.speciesId }
                            ?.let { species ->
                                appendLine(observation(species, observations.size - count))
                            }
                    }
                    appendLine("Drücke auf eine Entdeckung für mehr Informationen")
                }
            } else buildString {
                appendLine(fieldbookTitle)
                appendLine(fieldbookSubTitle)
                appendLine(emptyFieldbookText)
                append(emptyFieldbookBody)
            }
            DefaultHeaderLayout(
                iconId = R.drawable.fieldbook,
                ttsModel = ttsModel,
                title = fieldbookTitle,
                tts = ttsText,
                subtitle = fieldbookSubTitle
            )
            Card(modifier = Modifier.fillMaxWidth()) {
                if (observations.isNotEmpty()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(defaultPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(defaultPadding)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.semantics(mergeDescendants = true) {}
                        ) {
                            HeadlineSmall(youAlready)
                            Box(
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.star_filled),
                                    contentDescription = null,
                                    tint = signalDarkFun,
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
                            HeadlineSmall(animalsAndPlants(observations.size))
                        }
                        observations.forEachIndexed { count, obs ->
                            Row(
                                horizontalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                                    modifier = Modifier.clickable(onClick = {
                                    onNavigateToFieldbookPortrait(obs)
                                })) {
                                    species.find { species -> species.id == obs.speciesId }
                                        ?.let { species ->
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(
                                                    defaultPadding
                                                ),
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .padding(defaultPadding)
                                            ) {
                                                Image(
                                                    painterResource(species.imageSq),
                                                    contentDescription = null,
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier
                                                        .size(fieldbookAvatar)
                                                        .clip(CircleShape)
                                                )
                                                Text(
                                                    observation(species, observations.size - count),
                                                    style = MaterialTheme.typography.titleLarge
                                                )
                                            }
                                        }
                                }
                            }
                        }
                    }
                } else {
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
                                contentDescription = null,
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
                                contentDescription = null,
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
}

