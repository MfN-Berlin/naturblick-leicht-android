/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.seasondatastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import berlin.mfn.naturblick.leicht.Season
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.Month


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "season")

class SeasonDataStore(private val context: Context) {

    val today = LocalDate.now()

    val todaysSeason = when (today.month.value) {
//        in Month.MARCH.value..Month.MAY.value -> Season.SPRING
        in Month.JUNE.value..Month.AUGUST.value -> Season.SUMMER
        else -> Season.AUTUMN
//        in Month.SEPTEMBER.value..Month.NOVEMBER.value -> Season.AUTUMN
//        else -> Season.WINTER
    }


    fun seasonFlow(): Flow<Season> =
        context.dataStore.data.map { preferences ->
            Season.valueOf(preferences[SEASON] ?: todaysSeason.name)
        }

    suspend fun setSeason(season: Season) {
        context.dataStore.updateData {
            it.toMutablePreferences().also { preferences ->
                preferences[SEASON] = season.name
            }
        }
    }

    companion object {
        val SEASON = stringPreferencesKey("season")
    }
}