package com.example.assessmentkastack.di

import android.content.Context
import com.example.assessmentkastack.data.datastore.UserPreferences

object DataStoreModule {
    fun provideUserPreferences(context: Context): UserPreferences {
        return UserPreferences(context)
    }
}