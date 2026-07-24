package com.example.assessmentkastack.di

import com.example.assessmentkastack.data.database.AppDatabase
import com.example.assessmentkastack.data.datastore.UserPreferences
import com.example.assessmentkastack.data.repository.ChatRepository
import com.example.assessmentkastack.data.repository.ReminderRepository
import com.example.assessmentkastack.data.repository.UserRepository

object RepositoryModule {
    fun provideUserRepository(userPreferences: UserPreferences): UserRepository {
        return UserRepository(userPreferences)
    }

    fun provideChatRepository(database: AppDatabase): ChatRepository {
        return ChatRepository(database.chatDao())
    }

    fun provideReminderRepository(database: AppDatabase): ReminderRepository {
        return ReminderRepository(database.reminderDao())
    }
}