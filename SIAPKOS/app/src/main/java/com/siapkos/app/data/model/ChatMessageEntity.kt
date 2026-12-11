package com.siapkos.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val senderRole: String, // "USER" atau "ADMIN"
    val senderName: String,
    val message: String,
    val timestamp: String
)
