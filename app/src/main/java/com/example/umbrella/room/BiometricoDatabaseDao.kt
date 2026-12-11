package com.example.umbrella.room

import androidx.room.*
import com.example.umbrella.model.Biometrico
import kotlinx.coroutines.flow.Flow

@Dao
interface BiometricoDatabaseDao {
    @Query("SELECT * FROM biometricos ORDER BY id DESC")
    fun getBiometricos(): Flow<List<Biometrico>>

    @Query("SELECT * FROM biometricos WHERE id = :id")
    fun getBiometricoById(id: Long): Flow<Biometrico?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(biometrico: Biometrico)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun update(biometrico: Biometrico)

    @Delete
    suspend fun delete(biometrico: Biometrico)
}