package com.juliocezar.medify.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [MedEntity::class], version = 1, exportSchema = false)
abstract class MedDataBase : RoomDatabase() {
    abstract fun medDao(): MedDAO
}