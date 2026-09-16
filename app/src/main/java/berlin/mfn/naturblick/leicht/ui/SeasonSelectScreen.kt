/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import berlin.mfn.naturblick.leicht.R
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.speciesListNavTitle
import berlin.mfn.naturblick.leicht.ui.theme.LocalLayoutConfig
import berlin.mfn.naturblick.leicht.ui.theme.customColorButton
import berlin.mfn.naturblick.leicht.viewmodel.SeasonViewModel
import berlin.mfn.naturblick.leicht.viewmodel.TTSViewModel
import java.time.LocalDate
import java.time.Month


@Composable
fun SeasonSelectScreen(
    ttsViewModel: TTSViewModel,
    seasonViewModel: SeasonViewModel,
    onNavigateToSpeciesList: (Season) -> Unit
) {
    val layoutConfig = LocalLayoutConfig.current

    val today = LocalDate.now()
    val todaySeason = when (today.month.value) {
        in Month.MARCH.value..Month.MAY.value -> Season.SPRING
        in Month.JUNE.value..Month.AUGUST.value -> Season.SUMMER
        in Month.SEPTEMBER.value..Month.NOVEMBER.value -> Season.AUTUMN
        else -> Season.WINTER
    }

    val currentSeason by seasonViewModel.currentSeason.collectAsState()

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(horizontal = layoutConfig.edgePadding, vertical = layoutConfig.defaultPadding)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(layoutConfig.defaultPadding),
    ) {
        val subtitle = "Es ist ${todaySeason.gername}.\nWähle die Jahres-Zeit am besten entsprechend."
        val textSelected = buildAnnotatedString {
            append("Du hast den ")
            withStyle(
                style = SpanStyle(fontWeight = FontWeight.Black)
            ) {
                append(currentSeason.gername)
            }
            append(" ausgewählt.")
        }

        DefaultHeaderLayout(
            iconId = R.drawable.bird24,
            ttsModel = ttsViewModel,
            title = speciesListNavTitle,
            tts = "$subtitle\n$textSelected\nDrücke auf den grünen Knopf und starte deine Entdeckung im ${currentSeason.gername}.",
            subtitle = subtitle
        )

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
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
                        selected = s == currentSeason,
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
        }


        Text(textSelected)
        IconButton(
            "Starte deine Entdeckung im ${currentSeason.gername}",
            R.drawable.bird24,
            onClick = { onNavigateToSpeciesList(currentSeason) },
            colors = ButtonDefaults.buttonColors(containerColor = customColorButton)
        )
    }
}