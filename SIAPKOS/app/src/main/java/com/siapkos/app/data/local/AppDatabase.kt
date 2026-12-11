package com.siapkos.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.siapkos.app.data.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [KosEntity::class, BookingEntity::class, UserEntity::class, ChatMessageEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun siapkosDao(): SiapkosDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "siapkos_database_v2.db"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateInitialData(database.siapkosDao())
                }
            }
        }

        suspend fun populateInitialData(dao: SiapkosDao) {
            dao.insertAllUsers(
                listOf(
                    UserEntity(1, "User", "user@gmail.com", "081234567890", "USER", true),
                    UserEntity(2, "Admin SIAPKOS", "admin@siapkos.id", "081122334455", "ADMIN", true),
                    UserEntity(3, "Rizky Pratama", "rizky.p@gmail.com", "085712349876", "USER", true),
                    UserEntity(4, "Siti Rahmawati", "siti.rahma@gmail.com", "087845612390", "USER", true)
                )
            )

            val initialKos = listOf(
                KosEntity(
                    id = 1,
                    name = "Kos White House",
                    city = "Sukabumi, Jawa Barat",
                    address = "Jl. Surya Kencana No. 45, Sukabumi",
                    pricePerMonth = 750000,
                    rating = 4.8,
                    reviewCount = 186,
                    category = "Campur",
                    availableRooms = 4,
                    distanceKm = 1.2,
                    latitude = -6.9175,
                    longitude = 106.9271,
                    imageUrl = "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=800&q=80",
                    description = "Kos modern minimalis bernuansa putih bersih dengan akses jalan utama yang strategis. Dekat pusat kuliner, kampus, dan minimarket.",
                    facilities = "WiFi,AC,Kamar Mandi Dalam,Parkir Motor",
                    isFavorite = false
                ),
                KosEntity(
                    id = 2,
                    name = "Kos Serenity",
                    city = "Sukabumi, Jawa Barat",
                    address = "Jl. Melati No.12, Sukabumi",
                    pricePerMonth = 800000,
                    rating = 4.7,
                    reviewCount = 214,
                    category = "Putri",
                    availableRooms = 3,
                    distanceKm = 0.8,
                    latitude = -6.9210,
                    longitude = 106.9310,
                    imageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&q=80",
                    description = "Kos modern dengan fasilitas lengkap, lingkungan aman dan nyaman, cocok untuk pelajar maupun pekerja. Keamanan CCTV 24 jam.",
                    facilities = "WiFi,AC,Kamar Mandi Dalam,Parkir Motor",
                    isFavorite = true
                ),
                KosEntity(
                    id = 3,
                    name = "Kos Harmony",
                    city = "Sukabumi, Jawa Barat",
                    address = "Jl. Bhayangkara No. 88, Sukabumi",
                    pricePerMonth = 700000,
                    rating = 4.6,
                    reviewCount = 142,
                    category = "Putra",
                    availableRooms = 6,
                    distanceKm = 1.5,
                    latitude = -6.9140,
                    longitude = 106.9220,
                    imageUrl = "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=800&q=80",
                    description = "Hunian kos eksklusif khusus putra dengan sirkulasi udara sejuk, dapur bersama, dan area parkir luas.",
                    facilities = "WiFi,Kamar Mandi Dalam,Parkir Motor,Dapur Bersama",
                    isFavorite = false
                ),
                KosEntity(
                    id = 4,
                    name = "Kos Minimalis",
                    city = "Sukabumi, Jawa Barat",
                    address = "Jl. R.E. Martadinata No. 19, Sukabumi",
                    pricePerMonth = 650000,
                    rating = 4.5,
                    reviewCount = 98,
                    category = "Campur",
                    availableRooms = 2,
                    distanceKm = 2.1,
                    latitude = -6.9245,
                    longitude = 106.9355,
                    imageUrl = "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=800&q=80",
                    description = "Kos harga terjangkau dengan desain kontemporer modern, kasur springbed baru, dan koneksi internet berkecepatan tinggi.",
                    facilities = "WiFi,Parkir Motor,CCTV 24 Jam",
                    isFavorite = false
                )
            )
            dao.insertAllKos(initialKos)

            dao.insertBooking(
                BookingEntity(
                    id = 1,
                    kosId = 2,
                    kosName = "Kos Serenity",
                    kosImageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&q=80",
                    tenantName = "User",
                    tenantPhone = "081234567890",
                    pricePerMonth = 800000,
                    durationMonths = 1,
                    totalPrice = 800000,
                    startDate = "15 Des 2026",
                    paymentMethod = "Transfer Bank (BCA)",
                    status = "Menunggu Pembayaran",
                    paymentDeadline = "12 Des 2026, 23:59"
                )
            )
            dao.insertBooking(
                BookingEntity(
                    id = 2,
                    kosId = 1,
                    kosName = "Kos White House",
                    kosImageUrl = "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=800&q=80",
                    tenantName = "Rizky Pratama",
                    tenantPhone = "085712349876",
                    pricePerMonth = 750000,
                    durationMonths = 3,
                    totalPrice = 2250000,
                    startDate = "01 Des 2026",
                    paymentMethod = "Transfer Bank (Mandiri)",
                    status = "Aktif",
                    paymentDeadline = "Lunas"
                )
            )

            dao.insertMessage(
                ChatMessageEntity(1, "ADMIN", "Admin SIAPKOS", "Halo! Selamat datang di SIAPKOS. Ada yang bisa kami bantu seputar kos atau pembayaran?", "08:30")
            )
        }
    }
}
