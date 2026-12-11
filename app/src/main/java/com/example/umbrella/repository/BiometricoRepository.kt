package com.example.umbrella.repository

import com.example.umbrella.model.Biometrico
import com.example.umbrella.room.BiometricoDatabaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class BiometricoRepository @Inject constructor(
    private val biometricoDatabaseDao: BiometricoDatabaseDao
) {
    suspend fun addBiometrico(item: Biometrico) = biometricoDatabaseDao.insert(item)
    suspend fun updateBiometrico(item: Biometrico) = biometricoDatabaseDao.update(item)
    suspend fun deleteBiometrico(item: Biometrico) = biometricoDatabaseDao.delete(item)

    fun getAllBiometricos(): Flow<List<Biometrico>> =
        biometricoDatabaseDao.getBiometricos().flowOn(Dispatchers.IO)

    fun getBiometricoById(id: Long): Flow<Biometrico?> =
        biometricoDatabaseDao.getBiometricoById(id).flowOn(Dispatchers.IO)
}