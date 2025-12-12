package com.example.projetairbnb.ui.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.data.datastore.DataStoreManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    val dataStoreManager: DataStoreManager
) : ViewModel() {

    val isDarkMode = dataStoreManager.darkModeFlow.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        false
    )

    fun toogleDarkMode(isDarkMode: Boolean) {
        viewModelScope.launch {
            dataStoreManager.saveDarkMode(isDarkMode)
        }
    }

}