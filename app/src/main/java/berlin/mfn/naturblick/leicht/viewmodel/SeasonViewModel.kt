/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import berlin.mfn.naturblick.leicht.data.season.Season
import berlin.mfn.naturblick.leicht.data.season.SeasonPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.Month

class SeasonViewModel(
    private val repository: SeasonPreferencesRepository
) : ViewModel() {

    val selectedSeason: Flow<Season?> = repository.selectedSeason

    fun selectSeason(season: Season) {
        viewModelScope.launch {
            repository.updateSelectedSeason(season)
            repository.updateSeasonSelected(LocalDate.now())
        }
    }

    init {
        viewModelScope.launch {
            val lastSelectedDate = repository.seasonSelected.first()
            if (lastSelectedDate != null && hasCrossedChangepoint(lastSelectedDate)) {
                repository.updateSelectedSeason(null)
                repository.updateSeasonSelected(null)
            }
        }
    }

    fun hasCrossedChangepoint(last: LocalDate): Boolean {
        val today = LocalDate.now()

        val changeMonths = listOf(Month.MARCH, Month.JUNE, Month.SEPTEMBER, Month.DECEMBER)

        return (last.year..today.year).any { year ->
            changeMonths.any { month ->
                val changepoint = LocalDate.of(year, month, 1)
                changepoint.isAfter(last) && (changepoint.isBefore(today) || changepoint.isEqual(today))
            }
        }
    }

}