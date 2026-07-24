package com.example.assessmentkastack.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profiles")
data class UserProfileEntity(
    @PrimaryKey val id: String = "local_user",
    val name: String,
    val age: Int,
    val phone: String,
    val traitsJson: String,
    val lastSyncedAt: Long = 0L,
    val isDirty: Boolean = true
)