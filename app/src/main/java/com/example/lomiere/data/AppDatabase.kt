package com.example.lomiere.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.lomiere.models.Movie

@Database(entities = [Movie::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun movieDao(): MovieDao
}