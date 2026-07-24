package com.example.assessmentkastack.data.database


import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.assessmentkastack.data.database.converter.Converters
import com.example.assessmentkastack.data.database.dao.ChatDao
import com.example.assessmentkastack.data.database.dao.ReminderDao
import com.example.assessmentkastack.data.database.dao.UserProfileDao
import com.example.assessmentkastack.data.database.entity.ChatMessageEntity
import com.example.assessmentkastack.data.database.entity.ReminderEntity
import com.example.assessmentkastack.data.database.entity.UserProfileEntity

@Database(
    entities = [ChatMessageEntity::class, UserProfileEntity::class, ReminderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun reminderDao(): ReminderDao
}