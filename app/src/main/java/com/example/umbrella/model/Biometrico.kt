package com.example.umbrella.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "biometricos")
data class Biometrico(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo("azucar")
    val azucar: Double,
    @ColumnInfo("sistolica")
    val sistolica: Int,
    @ColumnInfo("diastolica")
    val diastolica: Int,
    @ColumnInfo("oxigenacion")
    val oxigenacion: Double,
    @ColumnInfo("fecha")
    val fecha: String
)