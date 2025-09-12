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
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class SpeciesViewModel(app: Application): AndroidViewModel(app) {

    private val dbSpecies = Db.getDb(application).speciesDao().getSpecies()
    val species = dbSpecies.flatMapLatest { species ->
        ObservedSpeciesStore.observedIdsFlow(application).map { selectedSpecies ->
            species.map { s ->
                Species(s, selectedSpecies.contains(s.id))
            }
        }
    }

    fun toggleObserved(speciesId: Int) {
        viewModelScope.launch {
            ObservedSpeciesStore.toggleObserved(application, speciesId)
        }
    }
}