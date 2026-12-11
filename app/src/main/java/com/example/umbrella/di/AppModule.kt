package com.example.umbrella.di

import android.content.Context
import androidx.room.Room
import com.example.umbrella.room.BiometricoDatabase
import com.example.umbrella.room.BiometricoDatabaseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun providesBiometricoDao(bioDatabase: BiometricoDatabase): BiometricoDatabaseDao {
        return bioDatabase.biometricoDao()
    }

    @Singleton
    @Provides
    fun providesBiometricoDatabase(@ApplicationContext context: Context): BiometricoDatabase {
        return Room.databaseBuilder(
            context,
            BiometricoDatabase::class.java,
            "umbrella_biometricos_db"
        ).fallbackToDestructiveMigration().build()
    }
}