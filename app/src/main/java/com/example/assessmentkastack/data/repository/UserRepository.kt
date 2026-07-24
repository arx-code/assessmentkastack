package com.example.assessmentkastack.data.repository

import com.example.assessmentkastack.data.datastore.UserPreferences
import com.example.assessmentkastack.model.UserProfile
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userPreferences: UserPreferences) {
    val userProfile: Flow<UserProfile> = userPreferences.userProfile

    suspend fun saveUserProfile(profile: UserProfile) {
        userPreferences.saveUserProfile(profile)
    }
}