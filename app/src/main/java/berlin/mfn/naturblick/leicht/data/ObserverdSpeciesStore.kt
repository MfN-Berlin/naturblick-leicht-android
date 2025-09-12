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
import kotlinx.coroutines.flow.map

val Context.observedSpeciesDataStore by preferencesDataStore("observed_species")

object ObservedSpeciesStore {

    private val OBSERVED_KEY = stringSetPreferencesKey("observed_ids")

    suspend fun saveObservedIds(context: Context, ids: Set<Int>) {
        context.observedSpeciesDataStore.edit { prefs ->
            prefs[OBSERVED_KEY] = ids.map { it.toString() }.toSet()
        }
    }

    val observedIdsFlow: (Context) -> Flow<Set<Int>> = { context ->
        context.observedSpeciesDataStore.data
            .map { prefs ->
                prefs[OBSERVED_KEY]?.map { it.toInt() }?.toSet() ?: emptySet()
            }
    }
}
