/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.fieldbook

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import berlin.mfn.naturblick.leicht.data.Converters
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.Serializable
import kotlin.time.Clock

@Entity(
    tableName = "observation"
)
@TypeConverters(Converters::class)
@Serializable
data class Observation(
    @PrimaryKey @ColumnInfo(name = "rowid") val speciesId: Int,
    val date: LocalDateTime,
    val isNew: Boolean
) {
    constructor(speciesId: Int) : this(
        speciesId, Clock.System.now().toLocalDateTime(
            TimeZone.currentSystemDefault()
        ),
        isNew = true
    )
}