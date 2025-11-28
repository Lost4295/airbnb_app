package com.example.projetairbnb.ui.viewModels

import androidx.lifecycle.ViewModel
import com.example.projetairbnb.ChatMessage
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ChatViewModel : ViewModel() {
    private val db = Firebase.firestore
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> get() = _messages

    init {
        db.collection("messages").orderBy("timestamp").addSnapshotListener { snapshot, _ ->
            snapshot?.let {
                _messages.value = it.documents.map { doc ->
                    ChatMessage(doc.getString("id") ?: "id-${doc.hashCode()}",
                        text= doc.getString("text") ?: "",
                        senderId = doc.getString("senderId") ?: "",
                        timestamp = doc.getLong("timestamp") ?: 0L,
                        senderName = doc.getString("senderName") ?: "None"
                    )
                }
            }
        }
    }

    fun sendMessage(text: String, currentUserId:String, senderName: String = "User") {
        val message = hashMapOf(
            "id" to "id-${System.currentTimeMillis()}",
            "senderId" to currentUserId, // Remplacez par l’ID
            "text" to text,
            "timestamp" to System.currentTimeMillis(),
            "senderName" to senderName
        )
        db.collection("messages").add(message)
    }
}
