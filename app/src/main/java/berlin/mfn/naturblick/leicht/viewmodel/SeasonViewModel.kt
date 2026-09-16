/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import berlin.mfn.naturblick.leicht.Season
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import java.time.Month

class SeasonViewModel(app: Application) : AndroidViewModel(app) {
    val today = LocalDate.now()

    val todaysSeason = when (today.month.value) {
        in Month.MARCH.value..Month.MAY.value -> Season.SPRING
        in Month.JUNE.value..Month.AUGUST.value -> Season.SUMMER
        in Month.SEPTEMBER.value..Month.NOVEMBER.value -> Season.AUTUMN
        else -> Season.WINTER
    }

    private val _currentSeason = MutableStateFlow(todaysSeason)
    val currentSeason: StateFlow<Season> = _currentSeason.asStateFlow()

    fun selectSeason(season: Season) {
        _currentSeason.value = season
    }
}