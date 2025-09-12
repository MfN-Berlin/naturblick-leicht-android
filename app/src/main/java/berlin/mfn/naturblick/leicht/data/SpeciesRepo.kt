/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import android.content.Context
import berlin.mfn.naturblick.leicht.data.room.DbSpeciesDao
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext


class SpeciesRepo(
    val speciesDao: DbSpeciesDao,
    private val context: Context,
    private val coroutineContext: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun getSpecies(): List<Species> {
        return withContext(coroutineContext) {
            val species = speciesDao.getSpecies()
            val observedIds = ObservedSpeciesStore.observedIdsFlow(context).first()
            species.map { s ->
                Species(
                    id = s.id,
                    name = s.name,
                    imageUrl = s.imageUrl,
                    isObserved = observedIds.contains(s.id)
                )
            }
        }
    }

    suspend fun setObserved(speciesId: Int, isObserved: Boolean) {
        val current = ObservedSpeciesStore.observedIdsFlow(context).first().toMutableSet()
        if (isObserved) current.add(speciesId) else current.remove(speciesId)
        ObservedSpeciesStore.saveObservedIds(context, current)
    }
}