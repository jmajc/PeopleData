package com.jakub.peopledata.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jakub.peopledata.data.model.PersonEntity

@Database(entities = [PersonEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun personDao(): PersonDao
}