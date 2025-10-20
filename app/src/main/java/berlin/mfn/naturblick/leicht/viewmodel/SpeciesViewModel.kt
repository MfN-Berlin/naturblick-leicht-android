/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import berlin.mfn.naturblick.leicht.data.ObservedSpeciesStore
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.room.Db
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class SpeciesViewModel(app: Application) : AndroidViewModel(app) {

    private val dbSpecies = Db.getDb(application).speciesDao().getSpecies()
    val level: Int = 1

    private val allSpecies = combine(
        dbSpecies,
        ObservedSpeciesStore.observedIdsFlow(application)
    ) { dbSpecies, observedIds ->
        dbSpecies.map {
            Species(it, it.id in observedIds)
        }
    }

    val levels = allSpecies.map {
        it.map { s -> s.level }.distinct().sorted()
    }
    private val _selectedLevel = MutableStateFlow(1)
    val selectedLevel: StateFlow<Int> = _selectedLevel
    fun setSelectedLevel(level: Int) {
        _selectedLevel.value = level
    }

    val speciesForSelectedLevel: Flow<List<Species>> =
        combine(allSpecies, _selectedLevel) { list, level ->
            list.filter { it.level == level }
        }

    fun getSpecies(id: Int): Flow<Species?> {
        return allSpecies.map { list ->
            list.find { it.id == id }
        }
    }

    fun toggleObserved(speciesId: Int) {
        viewModelScope.launch {
            ObservedSpeciesStore.toggleObserved(application, speciesId)
        }
    }
}