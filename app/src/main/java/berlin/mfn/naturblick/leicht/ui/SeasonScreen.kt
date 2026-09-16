/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.data.season.Season
import berlin.mfn.naturblick.leicht.speciesListNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import java.time.LocalDate
import java.time.Month


@Composable
fun SeasonScreen(
    modifier: Modifier = Modifier,
    seasonViewModel: SeasonViewModel,
    ttsViewModel: TTSViewModel,
    toSpeciesList: () -> Unit
) {
//    var selectedIndex by remember { mutableIntStateOf(0) }

    val today = LocalDate.now()
    val currentSeason = when (today.month.value) {
        in Month.MARCH.value..Month.MAY.value -> Season.SPRING
        in Month.JUNE.value..Month.AUGUST.value -> Season.SUMMER
        in Month.SEPTEMBER.value..Month.NOVEMBER.value -> Season.AUTUMN
        else -> Season.WINTER
    }

    val season by seasonViewModel.selectedSeason.collectAsState(null)
    val layoutConfig = LocalLayoutConfig.current

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
    ) {
        DefaultHeaderLayout(
            iconId = R.drawable.bird24,
            ttsModel = ttsViewModel,
            title = speciesListNavTitle,
            tts = "                           TO DO  _________________"
        )

        Text(buildAnnotatedString {
            appendLine("Es ist ${currentSeason.gername}.")
            appendLine("Wähle die Jahres-Zeit am besten entsprechend.")
        })

        SingleChoiceSegmentedButtonRow() {
            Season.entries.forEachIndexed { index, s ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = Season.entries.size
                    ),
                    onClick = {
                        seasonViewModel.selectSeason(s)
                    },
                    selected = if (season != null) s == season else s == currentSeason,
                    label = {
                        Icon(
                            painter = painterResource(s.iconId),
                            contentDescription = null,
                            modifier = Modifier.size(ButtonDefaults.SmallIconSize),
                            tint = Color.Unspecified
                        )
                    },
                    colors = SegmentedButtonDefaults.colors(activeContentColor = Color.Black)
                )
            }
        }

        season?.let { s ->
            Text("Du hast ${s.gername} ausgewählt.")
            IconButton(
                "Starte deine Entdeckung im ${s.gername}",
                R.drawable.bird24,
                onClick = toSpeciesList,
                colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
            )
        }
    }
}