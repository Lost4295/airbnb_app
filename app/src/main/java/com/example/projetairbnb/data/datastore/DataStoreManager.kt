package com.example.projetairbnb.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_prefs")


class DataStoreManager(val context: Context) {


    var uidFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[UserPreferences.UID] ?: ""
    }
    var nameFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[UserPreferences.NAME] ?: ""
    }

    suspend fun saveUid(newState: String) {
        context.dataStore.edit { preferences ->
            preferences[UserPreferences.UID] = newState
        }
    }
    suspend fun saveName(newState: String) {
        context.dataStore.edit { preferences ->
            preferences[UserPreferences.NAME] = newState
        }
    }
}