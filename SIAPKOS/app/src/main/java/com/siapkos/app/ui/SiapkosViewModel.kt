package com.siapkos.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.siapkos.app.data.local.AppDatabase
import com.siapkos.app.data.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class SiapkosViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).siapkosDao()

    val allKos: StateFlow<List<KosEntity>> = dao.getAllKos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteKos: StateFlow<List<KosEntity>> = dao.getFavoriteKos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookings: StateFlow<List<BookingEntity>> = dao.getAllBookings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val users: StateFlow<List<UserEntity>> = dao.getAllUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chatMessages: StateFlow<List<ChatMessageEntity>> = dao.getAllMessages()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedCategory = MutableStateFlow("Semua")
    val selectedCategory: StateFlow<String> = _selectedCategory

    private val _isAdminMode = MutableStateFlow(false)
    val isAdminMode: StateFlow<Boolean> = _isAdminMode

    fun setAdminMode(enabled: Boolean) {
        _isAdminMode.value = enabled
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun toggleFavorite(kos: KosEntity) {
        viewModelScope.launch {
            dao.updateFavorite(kos.id, !kos.isFavorite)
        }
    }

    fun createBooking(
        kos: KosEntity,
        durationMonths: Int,
        startDate: String,
        paymentMethod: String
    ) {
        viewModelScope.launch {
            val booking = BookingEntity(
                kosId = kos.id,
                kosName = kos.name,
                kosImageUrl = kos.imageUrl,
                tenantName = "User",
                tenantPhone = "081234567890",
                pricePerMonth = kos.pricePerMonth,
                durationMonths = durationMonths,
                totalPrice = kos.pricePerMonth * durationMonths,
                startDate = startDate.ifBlank { "15 Des 2026" },
                paymentMethod = paymentMethod,
                status = "Menunggu Pembayaran",
                paymentDeadline = "13 Des 2026, 23:59"
            )
            dao.insertBooking(booking)
        }
    }

    // --- ADMIN CRUD & ACTIONS ---
    fun saveKos(kos: KosEntity) {
        viewModelScope.launch {
            if (kos.id == 0) dao.insertKos(kos) else dao.updateKos(kos)
        }
    }

    fun deleteKos(kos: KosEntity) {
        viewModelScope.launch {
            dao.deleteKos(kos)
        }
    }

    fun updateBookingStatus(bookingId: Int, status: String) {
        viewModelScope.launch {
            dao.updateBookingStatus(bookingId, status)
        }
    }

    fun deleteBooking(booking: BookingEntity) {
        viewModelScope.launch {
            dao.deleteBooking(booking)
        }
    }

    fun toggleUserStatus(user: UserEntity) {
        viewModelScope.launch {
            dao.updateUserActiveStatus(user.id, !user.isActive)
        }
    }

    fun sendChatMessage(senderRole: String, senderName: String, text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            dao.insertMessage(
                ChatMessageEntity(
                    senderRole = senderRole,
                    senderName = senderName,
                    message = text.trim(),
                    timestamp = "Baru saja"
                )
            )
        }
    }
}
