/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlin.collections.map
import kotlin.collections.toSet

val Context.observedSpeciesDataStore by preferencesDataStore("observed_species")

object ObservedSpeciesStore {

    private val OBSERVED_KEY = stringSetPreferencesKey("observed_ids")

    suspend fun toggleObserved(context: Context, speciesId: Int) {
        context.observedSpeciesDataStore.edit { prefs ->
            val ids = prefs[OBSERVED_KEY]?.toMutableSet() ?: mutableSetOf()
            val speciesIdString = speciesId.toString()
            if (ids.contains(speciesIdString)) ids.remove(speciesIdString) else ids.add(speciesIdString)
            prefs[OBSERVED_KEY] = ids.toSet()
        }
    }

    fun observedIdsFlow(context: Context): Flow<Set<Int>> =
        context.observedSpeciesDataStore.data
            .map { prefs ->
                prefs[OBSERVED_KEY]?.map { it.toInt() }?.toSet() ?: emptySet()
            }
}
