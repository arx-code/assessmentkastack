package com.example.assessmentkastack.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.assessmentkastack.model.UserProfile
import com.example.assessmentkastack.utils.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = Constants.DATASTORE_NAME)

class UserPreferences(private val context: Context) {
    private val NAME_KEY = stringPreferencesKey("name")
    private val AGE_KEY = intPreferencesKey("age")
    private val PHONE_KEY = stringPreferencesKey("phone")
    private val TRAITS_KEY = stringSetPreferencesKey("traits")

    val userProfile: Flow<UserProfile> = context.dataStore.data.map { prefs ->
        UserProfile(
            name = prefs[NAME_KEY] ?: "",
            age = prefs[AGE_KEY] ?: 0,
            phone = prefs[PHONE_KEY] ?: "",
            traits = prefs[TRAITS_KEY]?.toList() ?: emptyList()
        )
    }

    suspend fun saveUserProfile(profile: UserProfile) {
        context.dataStore.edit { prefs ->
            prefs[NAME_KEY] = profile.name
            prefs[AGE_KEY] = profile.age
            prefs[PHONE_KEY] = profile.phone
            prefs[TRAITS_KEY] = profile.traits.toSet()
        }
    }
}