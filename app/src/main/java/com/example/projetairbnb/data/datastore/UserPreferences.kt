package com.example.projetairbnb.data.datastore



import androidx.datastore.preferences.core.stringPreferencesKey


object UserPreferences {
    val UID= stringPreferencesKey("uid")
    val NAME= stringPreferencesKey("name")
}