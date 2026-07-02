/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDate

class Converters {
  @TypeConverter
  fun fromTimestamp(value: Long?): LocalDate? {
    return value?.let { LocalDate.fromEpochDays(value) }
  }

  @TypeConverter
  fun dateToTimestamp(date: LocalDate?): Long? {
    return date?.toEpochDays()
  }

}