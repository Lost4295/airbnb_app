package com.example.projetairbnb.ui.viewModels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MessagesUserViewModelFactory(
    private val username: String,
    private val myID: String,
    private val context: Context
) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MessagesUserViewModel(username, myID, context) as T
    }
}