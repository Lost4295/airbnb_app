package com.example.projetairbnb.ui.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.data.datastore.DataStoreManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UidViewModel(
    val dataStoreManager: DataStoreManager
) : ViewModel() {

    val uid = dataStoreManager.uidFlow.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        ""
    )

    val name = dataStoreManager.nameFlow.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        ""
    )

    fun modifyUid(uid: String) {
        viewModelScope.launch {
            dataStoreManager.saveUid(uid)
        }
    }

    fun modifyName(name: String) {
        viewModelScope.launch {
            dataStoreManager.saveName(name)
        }
    }

}