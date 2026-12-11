package com.siapkos.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val kosId: Int,
    val kosName: String,
    val kosImageUrl: String,
    val tenantName: String = "User",
    val tenantPhone: String = "081234567890",
    val pricePerMonth: Int,
    val durationMonths: Int,
    val totalPrice: Int,
    val startDate: String,
    val paymentMethod: String,
    val status: String, // "Menunggu Pembayaran", "Aktif", "Selesai", "Ditolak"
    val paymentDeadline: String
)
