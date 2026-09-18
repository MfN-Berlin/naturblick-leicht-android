/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.data.seasondatastore.SeasonDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SeasonViewModel(private val seasonDataStore: SeasonDataStore) : ViewModel() {

    val season: StateFlow<Season> = seasonDataStore.seasonFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = seasonDataStore.todaysSeason
        )


    fun setSeason(season: Season) {
        viewModelScope.launch {
            seasonDataStore.setSeason(season)
        }
    }
}