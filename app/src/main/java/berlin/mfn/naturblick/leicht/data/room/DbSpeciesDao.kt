/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.room

import androidx.room.Dao
import androidx.room.Query
import berlin.mfn.naturblick.leicht.data.Species
import kotlinx.coroutines.flow.Flow

@Dao
interface DbSpeciesDao {

    @Query("SELECT * FROM portrait")
    fun getSpecies(): Flow<List<DbSpecies>>
}