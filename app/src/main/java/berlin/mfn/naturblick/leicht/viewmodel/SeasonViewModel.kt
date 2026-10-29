/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import androidx.lifecycle.ViewModel
import berlin.mfn.naturblick.leicht.Season
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SeasonViewModel : ViewModel() {

    private val _season = MutableStateFlow(Season.today())
    val season: StateFlow<Season> = _season.asStateFlow()

    fun setSeason(season: Season) {
        _season.value = season
    }
}
