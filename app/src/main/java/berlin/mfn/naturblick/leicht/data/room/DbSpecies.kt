/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "portrait"
)
data class DbSpecies(
    @PrimaryKey @ColumnInfo(name = "rowid") val id: Int,
    val name: String,
    val description: String,
    val location: String,
    @ColumnInfo(name = "initially_visible") val initiallyVisible: Int
)