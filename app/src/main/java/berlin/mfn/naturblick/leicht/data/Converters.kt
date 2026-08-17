/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime

class Converters {
  @TypeConverter
  fun fromTimestamp(value: String?): LocalDateTime? {
    return value?.let { LocalDateTime.parse(value) }
  }

  @TypeConverter
  fun dateToTimestamp(date: LocalDateTime?): String? {
    return date?.toString()
  }

}