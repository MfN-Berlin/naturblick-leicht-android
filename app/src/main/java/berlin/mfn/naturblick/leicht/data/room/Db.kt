/*
 * Copyright © 2025 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */
package berlin.mfn.naturblick.leicht.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [DbSpecies::class], version = 1)
abstract class Db : RoomDatabase() {
    abstract fun speciesDao(): DbSpeciesDao

    companion object {
        @Volatile
        private var INSTANCE: Db? = null
        fun getDb(applicationContext: Context): Db =
            INSTANCE ?: synchronized(this) {
                val it = Room.databaseBuilder(
                    applicationContext,
                    Db::class.java,
                    "species-db"
                )
                    .createFromAsset("django-leicht-db.sqlite3")
                    .fallbackToDestructiveMigration(true)
                    .build()
                INSTANCE = it
                it
            }
    }
}
