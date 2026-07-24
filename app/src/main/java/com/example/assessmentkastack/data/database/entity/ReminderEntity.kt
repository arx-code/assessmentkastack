package com.example.assessmentkastack.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val title: String,
    val scheduledTime: Long,
    val lastSyncedAt: Long = 0L,
    val isDirty: Boolean = true
)