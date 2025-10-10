/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "species"
)
data class DbSpecies(
    @PrimaryKey @ColumnInfo(name = "rowid") val id: Int,
    val name: String,
    @ColumnInfo(name = "image_url") val imageUrl: String,
    val recognize: String,
    @ColumnInfo(name = "good_to_know") val goodToKnow: String,
    val level: Int
)