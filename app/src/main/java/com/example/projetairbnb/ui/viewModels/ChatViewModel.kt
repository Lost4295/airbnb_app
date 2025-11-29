package com.example.projetairbnb.ui.viewModels


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.ChatMessage
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

open class ChatViewModel : ViewModel() {
    private val db = Firebase.firestore
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())

    //val myID = FirebaseAuth.getInstance().currentUser?.uid ?: ""
    val myID = System.currentTimeMillis().toString()
    val myName = "User_${(1000..9999).random()}"

    private val _usernames = MutableStateFlow<Map<String, String>>(emptyMap())
    val usernames = _usernames.asStateFlow()

    open fun loadName(userId: String) {
        if (userId == myID) {
            _usernames.value += (userId to myName)
            return
        }

        db.collection("users").document(userId)
            .addSnapshotListener { snap, _ ->
                val name = snap?.getString("username") ?: "Unknown"
                _usernames.value += (userId to name)
            }
    }

    open var messages: StateFlow<List<ChatMessage>> = _messages

    init {
        db.collection("messages").orderBy("timestamp").addSnapshotListener { snapshot, _ ->
            snapshot?.let {
                _messages.value = it.documents.map { doc ->
                    ChatMessage(
                        doc.getString("id") ?: "id-${doc.hashCode()}",
                        text = doc.getString("text") ?: "",
                        senderId = doc.getString("senderId") ?: "",
                        timestamp = doc.getLong("timestamp") ?: 0L,
                        senderName = doc.getString("senderName") ?: "None",
                        recieverId = doc.getString("recieverId") ?: "all"
                    )
                }
            }
        }
    }

    open fun getMessages(sender: String) {
        messages = _messages
            .map { list ->
                list.filter { msg ->
                    (msg.senderId == myID && msg.recieverId == sender) ||
                            (msg.senderId == sender && msg.recieverId == myID)
                }
            }
            .stateIn(
                scope = viewModelScope,
                initialValue = emptyList(),
                started = SharingStarted.WhileSubscribed()
            )
    }

    fun sendMessage(
        text: String,
        senderName: String = "",
        recieverId: String? = null
    ) {
        val sentText = text.trim()
        if (sentText.isEmpty()) return
        val id = recieverId ?: "all"
        val message = hashMapOf(
            "id" to "id-${System.currentTimeMillis()}",
            "senderId" to myID, // Remplacez par l’ID
            "text" to sentText,
            "recieverId" to id,
            "timestamp" to System.currentTimeMillis(),
            "senderName" to senderName
        )
        db.collection("messages").add(message)
    }

    private val _otherUserTyping = MutableStateFlow(false)
    open val otherUserTyping = _otherUserTyping.asStateFlow()

    open fun observeOtherUserTyping(conversationId:String, otherUserId: String) {
        db.collection("conversations")
            .document(conversationId)
            .collection("typing")
            .document(otherUserId)
            .addSnapshotListener { snapshot, _ ->
                _otherUserTyping.value = snapshot?.getBoolean("isTyping") ?: false
            }
    }
}
