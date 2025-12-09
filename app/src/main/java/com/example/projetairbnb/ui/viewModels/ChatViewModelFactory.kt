package com.example.projetairbnb.ui.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.projetairbnb.repositories.ChatInterface

class ChatViewModelFactory(private val myID: String, private val myName: String, private val chatRepository: ChatInterface) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ChatViewModel(myID, myName, chatRepository) as T
    }
}
