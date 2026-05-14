package com.marchel0036.cinemovie.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.marchel0036.cinemovie.model.Movie

@Database(
    entities = [Movie::class],
    version = 1,
    exportSchema = false
)
abstract class MovieDb : RoomDatabase() {

    abstract val dao: MovieDao

    companion object {

        @Volatile
        private var INSTANCE: MovieDb? = null

        fun getInstance(context: Context): MovieDb {

            synchronized(this) {

                var instance = INSTANCE

                if (instance == null) {

                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        MovieDb::class.java,
                        "movie.db"
                    ).build()

                    INSTANCE = instance
                }

                return instance
            }
        }
    }
}