package com.siapkos.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kos")
data class KosEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val city: String,
    val address: String,
    val pricePerMonth: Int,
    val rating: Double,
    val reviewCount: Int,
    val category: String, // "Putra", "Putri", "Campur"
    val availableRooms: Int = 5,
    val distanceKm: Double,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String,
    val description: String,
    val facilities: String,
    val isFavorite: Boolean = false
)
