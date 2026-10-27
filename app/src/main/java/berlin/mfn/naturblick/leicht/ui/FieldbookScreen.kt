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
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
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
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.SpeciesEntry
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.fieldbookNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.flowRowVerticalPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconRowPadding
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import java.util.Locale

val fieldbookSubTitle = "Hier sind alle Tiere und Pflanzen, die du entdeckt hast."

val emptyFieldbookText = "Dein Natur-Buch ist noch leer."

val emptyFieldbookBody = listOf(
    bas { append("Mach dich auf den Weg.") },
    bas {
        append("Fülle dein")
        withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
            append(" Natur-Buch ")
        }
        append("mit Tieren und Pflanzen.")
    },
    bas {
        append("Jede")
        withStyle(style = SpanStyle(fontWeight = FontWeight.Black)) {
            append(" Entdeckung ")
        }
        append("zählt.")
    }
)

const val youAlready = "Du hast bereits"
fun animalsAndPlants(count: Int): String {
    return if (count == 1) "Tier oder Pflanze entdeckt" else "Tiere und Pflanzen entdeckt."
}

fun observation(species: SpeciesEntry, count: Int, isTts: Boolean = false): String {
    return buildString {
        appendLine(
            if (isTts) {
                "Deine ${germanCount(count)} Entdeckung"
            } else {
                "Deine $count. Entdeckung."
            }
        )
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
fun EmptyFieldbookContent(
    modifier: Modifier = Modifier,
    layoutConfig: LayoutConfig,
    onNavigateToSpeciesList: () -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(layoutConfig.halfPadding),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(
                    R.drawable.star
                ),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.size(layoutConfig.iconSize)
            )
            Headline(
                text = emptyFieldbookText,
                style = MaterialTheme.typography.headlineSmall
            )
        }
        emptyFieldbookBody.forEach { s -> EasyText(s) }
        IconButton(
            "Gehe auf Entdeckungstour",
            R.drawable.bird24,
            onClick = onNavigateToSpeciesList,
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}

@Composable
fun StarWithCount(count: Int) {
    Box(
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.star_filled),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier
                .size(48.dp)
        )
        Text(
            text = "$count",
            color = Color.Black,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun FieldbookScreen(
    viewModel: FieldbookViewModel,
    ttsModel: TTSViewModel,
    onNavigateToFieldbookPortrait: (Observation) -> Unit,
    onNavigateToSpeciesList: () -> Unit
) {
    val observationsOpt by viewModel.observations.collectAsState(null)
    val orientation = LocalConfiguration.current.orientation
    val layoutConfig = LocalLayoutConfig.current
    observationsOpt?.let { observations ->
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(
                    horizontal = layoutConfig.edgePadding,
                    vertical = layoutConfig.defaultPadding
                )
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
        ) {
            val ttsText = if (observations.isNotEmpty()) {
                buildString {
                    appendLine(fieldbookNavTitle)
                    appendLine(fieldbookSubTitle)
                    append(youAlready)
                    append(observations.size)
                    appendLine(animalsAndPlants(observations.size))
                    observations.forEachIndexed { count, obs ->
                        speciesList.find { species -> species.id == obs.speciesId }
                            ?.let { species ->
                                appendLine(observation(species, observations.size - count, true))
                            }
                    }
                    appendLine("Drücke auf eine Entdeckung für mehr Informationen")
                }
            } else buildString {
                appendLine(fieldbookNavTitle)
                appendLine(fieldbookSubTitle)
                appendLine(emptyFieldbookText)
                append(emptyFieldbookBody)
            }
            DefaultHeaderLayout(
                iconId = R.drawable.fieldbook,
                ttsModel = ttsModel,
                title = fieldbookNavTitle,
                tts = ttsText,
                subtitle = AnnotatedString(fieldbookSubTitle)
            )
            Card(modifier = Modifier.fillMaxWidth()) {
                if (observations.isNotEmpty()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(layoutConfig.defaultPadding)
                    ) {
                        FlowRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .semantics(mergeDescendants = true) {},
                            horizontalArrangement = Arrangement.spacedBy(iconRowPadding),
                            itemVerticalAlignment = Alignment.CenterVertically,
                            verticalArrangement = Arrangement.spacedBy(flowRowVerticalPadding)
                        ) {
                            HeadlineSmall(youAlready)
                            StarWithCount(observations.size)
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
                                    })
                                ) {
                                    speciesList.find { species -> species.id == obs.speciesId }
                                        ?.let { species ->
                                            Box {
                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(
                                                        layoutConfig.defaultPadding
                                                    ),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    modifier = Modifier
                                                        .padding(layoutConfig.defaultPadding)
                                                ) {
                                                    Image(
                                                        painterResource(species.imageResourceIdSq),
                                                        contentDescription = null,
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .size(layoutConfig.fieldbookAvatar)
                                                            .clip(CircleShape)
                                                    )
                                                    BodyText(
                                                        observation(
                                                            species,
                                                            observations.size - count
                                                        )
                                                    )
                                                }
                                                Icon(
                                                    painter = painterResource(species.season.iconId),
                                                    contentDescription = null,
                                                    modifier = Modifier
                                                        .align(Alignment.TopEnd)
                                                        .padding(layoutConfig.defaultPadding)
                                                        .size(ButtonDefaults.MediumIconSize),
                                                    tint = Color.Unspecified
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
                                    .padding(layoutConfig.defaultPadding)
                                    .weight(1f),
                                layoutConfig,
                                onNavigateToSpeciesList

                            )
                            Image(
                                painter = painterResource(R.drawable.naturblick_torben_geeck),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .padding(layoutConfig.defaultPadding)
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
                                    .padding(layoutConfig.defaultPadding)
                                    .clip(MaterialTheme.shapes.medium)
                                    .aspectRatio(4f / 3f)
                                    .fillMaxWidth()
                            )
                            EmptyFieldbookContent(
                                modifier = Modifier
                                    .padding(layoutConfig.defaultPadding),
                                layoutConfig,
                                onNavigateToSpeciesList
                            )
                        }

                    }
                }
            }
        }
    }
}

