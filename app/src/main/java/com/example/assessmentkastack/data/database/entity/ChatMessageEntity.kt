package com.example.assessmentkastack.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.assessmentkastack.model.MessageMeta

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey val id: String,
    val sender: String,
    val message: String,
    val timestamp: Long,
    val meta: MessageMeta,
    val lastSyncedAt: Long = 0L,
    val isDirty: Boolean = true
)