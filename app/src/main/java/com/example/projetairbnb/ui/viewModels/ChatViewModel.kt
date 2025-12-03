package com.example.projetairbnb.ui.viewModels


import RetrofitInstance
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.MainActivity.Companion.isVisible
import com.example.projetairbnb.service.NotificationData
import com.example.projetairbnb.ui.components.ChatMessage
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FieldValue.serverTimestamp
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


open class ChatViewModel(private val myID: String, private val myName: String) : ViewModel() {
    private val db = Firebase.firestore
    private val _allMessages = MutableStateFlow<List<ChatMessage>>(emptyList())


    private val _usernames = MutableStateFlow<Map<String, String>>(emptyMap())
    val usernames = _usernames.asStateFlow()

    open fun loadName(userId: String) {
        if (userId == myID) {
            _usernames.value += (userId to myName)
            return
        }

        db.collection("users").document(userId)
            .addSnapshotListener { snap, _ ->
                val nameFromFirestore = snap?.getString("username") ?: "Unknown"
                _usernames.value += (userId to nameFromFirestore)
            }
    }

    private val _conversationMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _conversationMessages

    init {
        db.collection("messages").orderBy("timestamp").addSnapshotListener { snapshot, _ ->
            snapshot?.let {
                _allMessages.value = it.documents.map { doc ->
                    ChatMessage(
                        doc.getString("id") ?: "id-${doc.hashCode()}",
                        text = doc.getString("text") ?: "",
                        senderId = doc.getString("senderId") ?: "",
                        timestamp = doc.getTimestamp("timestamp") ?: Timestamp.now(),
                        senderName = doc.getString("senderName") ?: "None",
                        recieverId = doc.getString("recieverId") ?: "all"
                    )
                }.sortedBy { it.timestamp }
            }
        }
    }


    open fun getMessages(sender: String) {
        viewModelScope.launch {
            _allMessages.collect { list ->
                _conversationMessages.value =
                    list.filter { msg ->
                        (msg.senderId == myID && msg.recieverId == sender) ||
                                (msg.senderId == sender && msg.recieverId == myID)
                    }
            }
        }
    }

    fun sendMessage(
        text: String,
        senderName: String = "",
        recieverId: String? = null,
        conversationId: String
    ) {
        val sentText = text.trim()
        if (sentText.isEmpty()) return
        val id = recieverId ?: "all"
        val message = hashMapOf(
            "id" to "id-${System.currentTimeMillis()}",
            "senderId" to myID, // Remplacez par l’ID
            "text" to sentText,
            "recieverId" to id,
            "conversationId" to conversationId,
            "timestamp" to serverTimestamp(),
            "senderName" to senderName,
            "read" to false
        )
        db.collection("messages").add(message)
        Log.d("ChatViewModel", "Sending notification to $id")
        viewModelScope.launch {
            RetrofitInstance.notificationApi.sendNotification(
                NotificationData(
                    sender = myName,
                    receiver = id,
                    text = sentText,
                    senderId = myID
                )
            )
        }
    }

    private val _otherUserTyping = MutableStateFlow(false)
    open val otherUserTyping = _otherUserTyping.asStateFlow()

    open fun observeOtherUserTyping(conversationId: String, otherUserId: String) {
        db.collection("conversations")
            .document(conversationId)
            .collection("typing")
            .document(otherUserId)
            .addSnapshotListener { snapshot, _ ->
                _otherUserTyping.value = snapshot?.getBoolean("isTyping") ?: false
            }
    }
}
