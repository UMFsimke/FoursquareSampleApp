package com.interview.android.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.interview.android.BuildConfig
import com.interview.android.data.database.dao.PlaceDao
import com.interview.android.data.database.model.PlaceDatabaseEntity

@Database(entities = [PlaceDatabaseEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    companion object {

        @JvmStatic
        fun initDatabase(applicationContext: Context): AppDatabase {
            return Room.databaseBuilder(
                applicationContext,
                AppDatabase::class.java,
                BuildConfig.DATABASE_NAME,
            ).build()
        }
    }

    abstract fun placeDao(): PlaceDao
}