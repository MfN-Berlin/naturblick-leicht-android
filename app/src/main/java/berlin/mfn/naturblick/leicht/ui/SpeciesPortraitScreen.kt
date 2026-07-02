/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.viewmodel.SpeciesViewModel
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

@Composable
fun SpeciesPortraitScreen(speciesId: Int, viewModel: SpeciesViewModel) {
    val species by viewModel.getSpecies(speciesId).collectAsState(initial = null)
    val isDark = isSystemInDarkTheme()
    species?.let { species ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                SpeciesImage(
                    species,
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (species.isObserved) {
                        SeenBadge()
                    }
                }
                SpeciesSound(
                    species, modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.oval),
                    contentDescription = "oval",
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                )
            }
            Text(
                species.name,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
            )

            Card(
                modifier = Modifier.fillMaxSize(), shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = 0.dp,
                    bottomEnd = 0.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest, // default
                    contentColor = if (isDark) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.inverseOnSurface
                )
            ) {
                Text(
                    text = "Information",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
                species.description.split("#").forEach {
                    Text(
                        it,
                        modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)
                    )
                }

                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxSize(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Tipp",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        Text(
                            species.location,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                }
            }
            val context = LocalContext.current
            val scope = rememberCoroutineScope()
            Button(onClick = {
                scope.launch {
                    FieldbookDb.db(context).fieldbook().insertObservation(
                        Observation(speciesId)
                    )
                }
            }) {
                Text("Gesehen")
            }
        }
    }
}
