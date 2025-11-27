package com.example.projetairbnb.data.datastore



import androidx.datastore.preferences.core.booleanPreferencesKey


object UserPreferences {
    val DARK_MODE= booleanPreferencesKey("dark_mode")
}