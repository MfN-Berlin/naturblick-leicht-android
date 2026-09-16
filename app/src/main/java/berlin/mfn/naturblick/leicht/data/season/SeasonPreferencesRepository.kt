/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.season

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import berlin.mfn.naturblick.leicht.R
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate


enum class Season(val gername: String, val iconId: Int) {
    WINTER("Winter", R.drawable.winter_24px),
    SPRING("Frühling", R.drawable.spring_24px),
    SUMMER("Sommer", R.drawable.sunny_24px),
    AUTUMN("Herbst", R.drawable.autumn_24px)
}

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "seasonprefs")


class SeasonPreferencesRepository(private val context: Context) {

    companion object Keys {
        val SELECTED_SEASON = stringPreferencesKey("selected_season")
        val SEASON_SELECTED_DATE = longPreferencesKey("season_selected_date")
    }

    val selectedSeason: Flow<Season?> = context.dataStore.data.map { d ->
        d[SELECTED_SEASON]?.let {
            Season.valueOf(it)
        }
    }

    val seasonSelected: Flow<LocalDate?> = context.dataStore.data.map { d ->
        d[SEASON_SELECTED_DATE]?.let { epochDay ->
            LocalDate.ofEpochDay(epochDay)
        }
    }

    suspend fun updateSeasonSelected(seasonSelectedDate: LocalDate?) {
        context.dataStore.edit { prefs ->
            if (seasonSelectedDate != null) {
                prefs[SEASON_SELECTED_DATE] = seasonSelectedDate.toEpochDay()
            } else {
                prefs.remove(SEASON_SELECTED_DATE)
            }
        }
    }

    suspend fun updateSelectedSeason(selectedSeason: Season?) {
        context.dataStore.edit { prefs ->
            if (selectedSeason != null) {
                prefs[SELECTED_SEASON] = selectedSeason.name
            } else {
                prefs.remove(SELECTED_SEASON)
            }
        }
    }
}