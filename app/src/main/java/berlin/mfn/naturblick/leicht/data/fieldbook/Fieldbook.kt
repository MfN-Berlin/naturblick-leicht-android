/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.fieldbook

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface Fieldbook {
    @Query("SELECT * FROM observation ORDER BY date DESC")
    fun getObservations(): Flow<List<Observation>>

    @Query("SELECT * FROM observation WHERE rowid = :speciesId LIMIT 1")
    fun getObservation(speciesId: Int): Flow<Observation?>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertObservation(observation: Observation)

    @Query("DELETE FROM observation WHERE rowid = :speciesId")
    suspend fun deleteObservation(speciesId: Int)

    @Query("SELECT COUNT(*) FROM observation WHERE isNew = 1")
    fun getNumNewItems(): Flow<Int>

    @Query("UPDATE observation SET isNew = 0 WHERE isNew = 1")
    suspend fun markAllSeen()
}