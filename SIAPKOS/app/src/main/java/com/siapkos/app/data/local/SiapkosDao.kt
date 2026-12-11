package com.siapkos.app.data.local

import androidx.room.*
import com.siapkos.app.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SiapkosDao {
    // KOS CRUD
    @Query("SELECT * FROM kos ORDER BY id DESC")
    fun getAllKos(): Flow<List<KosEntity>>

    @Query("SELECT * FROM kos WHERE isFavorite = 1")
    fun getFavoriteKos(): Flow<List<KosEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKos(kos: KosEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllKos(kosList: List<KosEntity>)

    @Update
    suspend fun updateKos(kos: KosEntity)

    @Delete
    suspend fun deleteKos(kos: KosEntity)

    @Query("UPDATE kos SET isFavorite = :isFav WHERE id = :kosId")
    suspend fun updateFavorite(kosId: Int, isFav: Boolean)

    // BOOKING MANAGEMENT
    @Query("SELECT * FROM bookings ORDER BY id DESC")
    fun getAllBookings(): Flow<List<BookingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: BookingEntity)

    @Query("UPDATE bookings SET status = :newStatus WHERE id = :bookingId")
    suspend fun updateBookingStatus(bookingId: Int, newStatus: String)

    @Delete
    suspend fun deleteBooking(booking: BookingEntity)

    // USER MANAGEMENT
    @Query("SELECT * FROM users ORDER BY id ASC")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllUsers(users: List<UserEntity>)

    @Query("UPDATE users SET isActive = :active WHERE id = :userId")
    suspend fun updateUserActiveStatus(userId: Int, active: Boolean)

    // CHAT SUPPORT
    @Query("SELECT * FROM chat_messages ORDER BY id ASC")
    fun getAllMessages(): Flow<List<ChatMessageEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(msg: ChatMessageEntity)
}
