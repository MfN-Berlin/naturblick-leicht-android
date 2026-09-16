/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import berlin.mfn.naturblick.leicht.data.season.Season
import berlin.mfn.naturblick.leicht.data.season.SeasonPreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.Month

sealed interface SeasonSelection {
    data object Loading : SeasonSelection
    data class Loaded(val season: Season?) : SeasonSelection
}


class SeasonViewModel(
    private val repository: SeasonPreferencesRepository
) : ViewModel() {

    val selectedSeason: StateFlow<SeasonSelection> = repository.selectedSeason
        .map { SeasonSelection.Loaded(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SeasonSelection.Loading
        )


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
                changepoint.isAfter(last) && (changepoint.isBefore(today) || changepoint.isEqual(
                    today
                ))
            }
        }
    }
}

class SeasonViewModelFactory(
    private val repository: SeasonPreferencesRepository,
) :
    ViewModelProvider.NewInstanceFactory() {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = SeasonViewModel(
        repository
    ) as T
}