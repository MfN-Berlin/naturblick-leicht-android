/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.data.speciesList
import berlin.mfn.naturblick.leicht.speciesListNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.flowRowVerticalPadding
import berlin.mfn.naturblick.leicht.ui.theme.iconRowPadding
import berlin.mfn.naturblick.leicht.ui.theme.signalDarkFun
import berlin.mfn.naturblick.leicht.ui.theme.white
import berlin.mfn.naturblick.leicht.viewmodel.FieldbookViewModel
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel

fun summerText(season: Season): AnnotatedString {
    return buildAnnotatedString {
        append("Hier sind Tiere und Pflanzen, die du im")
        withStyle(
            style = SpanStyle(fontWeight = FontWeight.Black)
        ) {
            append(" ${season.gername} ")
        }
        append("entdecken kannst.")
    }
}

fun speciesListTts(season: Season): String {
    return buildString {
        appendLine(speciesListNavTitle)
        appendLine(summerText(season))
        append("Drücke auf die Tier und Pflanzenbilder für mehr Informationen.")
    }
}


@Composable
fun SpeciesCard(
    speciesId: Int,
    isObserved: Boolean,
    openSpeciesPortrait: (Int) -> Unit,
    openFieldbookPortrait: (Int) -> Unit
) {
    val species = speciesList.find { it.id == speciesId }!!
    val paddingsAndColumns = LocalLayoutConfig.current
    Column(
        verticalArrangement = Arrangement.spacedBy(paddingsAndColumns.halfPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = {
                if (isObserved) openFieldbookPortrait(speciesId) else openSpeciesPortrait(
                    speciesId
                )
            })
    ) {
        if (!isObserved) {
            Image(
                painterResource(species.imageResourceIdSq),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxWidth()
                    .clip(CircleShape)
            )
        } else {
            Image(
                painterResource(R.drawable.star_filled),
                contentDescription = null,
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxWidth()
            )
        }
        Text(
            species.name,
            color = if (isObserved) signalDarkFun else white,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics {
                contentDescription =
                    if (isObserved) "${species.name}, entdeckt" else species.name
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}


@Composable
fun Counter(viewModel: FieldbookViewModel, currentSeason: Season) {
    val count by viewModel.obsCount(currentSeason).collectAsState(0)
    val total = speciesList.filter { it.season.contains(currentSeason) }.size

    FlowRow(
        itemVerticalAlignment = Alignment.CenterVertically,
        verticalArrangement = Arrangement.spacedBy(flowRowVerticalPadding)
    ) {
        repeat(count) {
            Icon(
                painter = painterResource(R.drawable.star_small),
                contentDescription = null,
                tint = signalDarkFun,
                modifier = Modifier.padding(horizontal = iconRowPadding)
            )
        }
        repeat(total - count) {
            Icon(
                painter = painterResource(R.drawable.star),
                contentDescription = null,
                tint = signalDarkFun,
                modifier = Modifier.padding(horizontal = iconRowPadding)
            )
        }
    }
    Text(
        text = "$count von $total im ${currentSeason.gername} entdeckt",
        style = MaterialTheme.typography.bodyMedium
    )
}


@Composable
fun SpeciesListScreen(
    ttsModel: TTSViewModel,
    viewModel: FieldbookViewModel,
    seasonViewModel: SeasonViewModel,
    onNavigateToSpeciesPortrait: (Int) -> Unit,
    onNavigateToFieldbookPortrait: (Int) -> Unit
) {
    val orientation = LocalConfiguration.current.orientation
    val observations by viewModel.observations.collectAsState(emptyList())
    val layoutConfig = LocalLayoutConfig.current
    val currentSeason by seasonViewModel.season.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .statusBarsPadding(),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
    ) {
        Column(
            modifier = Modifier
                .padding(
                    horizontal = layoutConfig.edgePadding,
                    vertical = layoutConfig.defaultPadding
                ),
            verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
        ) {
            DefaultHeaderLayout(
                iconId = currentSeason.iconId,
                ttsModel = ttsModel,
                title = speciesListNavTitle,
                tts = speciesListTts(currentSeason),
                subtitle = summerText(currentSeason),
                iconTint = Color.Unspecified
            )

            Counter(viewModel, currentSeason)
            GridLayout(
                orientation = orientation,
                modifier = if (orientation == ORIENTATION_LANDSCAPE)
                    Modifier.padding(layoutConfig.defaultPadding)
                else
                    Modifier.padding(vertical = layoutConfig.defaultPadding),
                items = speciesList
                    .filter { it.season.contains(currentSeason) && !it.isDifficult }
                    .map { s ->
                        {
                            SpeciesCard(
                                s.id,
                                isObserved = observations.find { it.speciesId == s.id } != null,
                                openSpeciesPortrait = onNavigateToSpeciesPortrait,
                                openFieldbookPortrait = onNavigateToFieldbookPortrait)
                        }
                    }
            )
        }
        Card(
            shape =
                RoundedCornerShape(
                    0.dp
                ),
            colors = CardDefaults.cardColors().copy(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiary
            )
        ) {
            Column(
                modifier = Modifier
                    .padding(
                        horizontal = layoutConfig.edgePadding,
                        vertical = layoutConfig.defaultPadding
                    ),
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                BodyText(text = "Jetzt wird es schwieriger: Diese Tiere und Pflanzen sind nicht überall zu sehen.")
                Spacer(modifier = Modifier.height(16.dp))
                GridLayout(
                    orientation = orientation,
                    modifier = if (orientation == ORIENTATION_LANDSCAPE)
                        Modifier.padding(layoutConfig.defaultPadding)
                    else
                        Modifier.padding(vertical = layoutConfig.defaultPadding),
                    items = speciesList
                        .filter { it.season.contains(currentSeason) && it.isDifficult }
                        .map { s ->
                            {
                                SpeciesCard(
                                    s.id,
                                    isObserved = observations.find { it.speciesId == s.id } != null,
                                    openSpeciesPortrait = onNavigateToSpeciesPortrait,
                                    openFieldbookPortrait = onNavigateToFieldbookPortrait)
                            }
                        }
                )
            }
        }
    }
}
