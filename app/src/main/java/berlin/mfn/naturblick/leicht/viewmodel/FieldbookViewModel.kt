/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import berlin.mfn.naturblick.leicht.Season
import berlin.mfn.naturblick.leicht.data.fieldbook.FieldbookDb
import berlin.mfn.naturblick.leicht.data.fieldbook.Observation
import berlin.mfn.naturblick.leicht.data.speciesList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FieldbookViewModel(app: Application) : AndroidViewModel(app) {

    private val fieldbook = FieldbookDb.db(app).fieldbook()
    fun getObservation(speciesId: Int): Flow<Observation?> {
        return fieldbook.getObservation(speciesId)
    }

    val observations = fieldbook.getObservations()

    val numNewItems = fieldbook.getNumNewItems()

    fun obsCount(currentSeason: Season, isDifficult: Boolean? = null): Flow<Int> {
        val seasonSpeciesIds = speciesList.filter {
            it.season == currentSeason
        }.filter {
            if (isDifficult != null) it.isDifficult == isDifficult else true
        }.map { it.id }
        return observations.map { obss ->
            obss.filter {
                seasonSpeciesIds.contains(it.speciesId)
            }
        }.map { it.size }
    }
}