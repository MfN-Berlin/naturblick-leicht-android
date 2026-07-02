/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.data.fieldbook

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Observation::class], version = 1)
abstract class FieldbookDb: RoomDatabase(){

    abstract fun fieldbook(): Fieldbook
    companion object {
        @Volatile
        private var INSTANCE: FieldbookDb? = null
        fun db(applicationContext: Context): FieldbookDb =
            INSTANCE ?: synchronized(this) {
                val it = Room.databaseBuilder(
                    applicationContext,
                    FieldbookDb::class.java,
                    "observation-db"
                ).build()
                INSTANCE = it
                it
            }
    }
}