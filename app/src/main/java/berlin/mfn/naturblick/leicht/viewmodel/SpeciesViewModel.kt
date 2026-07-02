/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import berlin.mfn.naturblick.leicht.data.Species
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb
import berlin.mfn.naturblick.leicht.data.room.Db
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

@OptIn(ExperimentalCoroutinesApi::class)
class SpeciesViewModel(app: Application) : AndroidViewModel(app) {

    private val dbSpecies = Db.getDb(application).speciesDao().getSpecies()
    private val observations = FieldbookDb.db(application).fieldbook().getObservations()
    val allSpecies = combine(
        dbSpecies,
        observations
    ) { dbSpecies, observations ->
        dbSpecies.map { species ->
            Species(species, observations.find { it.speciesId == species.id })
        }
    }

    fun getSpecies(id: Int): Flow<Species?> {
        return allSpecies.map { list ->
            list.find { it.id == id }
        }
    }
}