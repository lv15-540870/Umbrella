package com.example.umbrella.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.umbrella.model.Biometrico

@Database(entities = [Biometrico::class], version = 1, exportSchema = false)
abstract class BiometricoDatabase : RoomDatabase() {
    abstract fun biometricoDao(): BiometricoDatabaseDao
}