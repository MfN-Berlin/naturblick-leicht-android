/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.ui.theme.defaultPadding
import berlin.mfn.naturblick.leicht.ui.theme.edgePadding
import berlin.mfn.naturblick.leicht.ui.theme.gray
import berlin.mfn.naturblick.leicht.ui.theme.halfPadding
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
    Column(
        verticalArrangement = Arrangement.spacedBy(defaultPadding)
    ) {
        Column {
            Headline(text = s.name)
            BodyText(text = s.description)
        }
        Column {
            Headline(
                text = tip,
                style = MaterialTheme.typography.headlineSmall
            )
            BodyText(text = s.tip)
        }
        BodyText(
            text = didYouDiscover(s.articleAccusative, s.name),
            fontWeight = FontWeight.Bold
        )
        Row(
            horizontalArrangement = if (orientation == ORIENTATION_LANDSCAPE) Arrangement.Center else Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                text = "Ja, entdeckt.",
                resourceId = R.drawable.smile,
                onClick = { onSpeciesDiscovered(s) },
                colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
            )
            Spacer(modifier = Modifier.width(defaultPadding))
            IconButton(
                text = "Nein, noch nicht.",
                resourceId = R.drawable.cross,
                onClick = back,
                colors = ButtonDefaults.buttonColors(containerColor = gray)
            )
        }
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = edgePadding, vertical = defaultPadding)
                .fillMaxSize()
        ) {
            val rowModifier =
                if (orientation == ORIENTATION_LANDSCAPE) Modifier.padding(horizontal = halfPadding) else Modifier
            Row(
                horizontalArrangement = Arrangement.End,
                modifier = rowModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.bird24),
                    contentDescription = "",
                    tint = Color.Unspecified
                )
                Spacer(modifier = Modifier.width(8.dp))
                Headline(text = "Entdecken", modifier = Modifier.weight(1f))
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
            Card {
                DefaultLayout(orientation, modifier = Modifier.padding(defaultPadding), left = {
                    Image(
                        painterResource(s.image),
                        contentDescription = s.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.medium)
                            .aspectRatio(1f)
                    )
                }, right = {
                    PortraitContent(ORIENTATION_LANDSCAPE, s, onSpeciesDiscovered, onBack)
                })
            }
        }
    }
}
