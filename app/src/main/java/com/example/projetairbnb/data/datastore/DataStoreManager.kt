package com.example.projetairbnb.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_prefs")


class DataStoreManager(val context: Context) {


    var darkModeFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[UserPreferences.DARK_MODE] ?: false
    }

    suspend fun saveDarkMode(newState: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[UserPreferences.DARK_MODE] = newState
        }
    }
}