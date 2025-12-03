package com.example.projetairbnb.ui.viewModels

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.projetairbnb.MainActivity
import com.example.projetairbnb.notifications.NotificationHandler
import com.example.projetairbnb.ui.components.MessageUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MessagesUserViewModel(
    private val username: String,
    private val myID: String,
    private val context: Context
) : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    private val _users = MutableStateFlow<List<MessageUser>>(emptyList())
    val users = _users.asStateFlow()

    private val _unreadByUser = MutableStateFlow<Map<String, Int>>(emptyMap())
    val unreadByUser: StateFlow<Map<String, Int>> = _unreadByUser.asStateFlow()
    private val _unreadMesage = MutableStateFlow(false)
    val unreadMessage: StateFlow<Boolean> = _unreadMesage.asStateFlow()

    init {
        registerUser()
        observeUsers()
    }

    private fun observeUsers() {
        db.collection("users").addSnapshotListener { snapshot, _ ->
            if (snapshot != null) {
                val list = snapshot.documents.map { doc ->
                    if (doc.getString("username") == username) {
                        return@map null
                    }
                    MessageUser(
                        id = doc.id,
                        username = doc.getString("username") ?: "",
                    )
                }
                _users.value = list.filterNotNull()
            }
        }
    }

    fun observeUnreadMessages() {
        db.collection("messages")
            .whereEqualTo("recieverId", myID)
            .whereEqualTo("read", false)
            .addSnapshotListener { snapshot, _ ->
                val map = mutableMapOf<String, Int>()
                val unread = snapshot?.documents?.isNotEmpty() == true
                snapshot?.documents?.forEach { doc ->
                    val senderId = doc.getString("senderId") ?: return@forEach
                    map[senderId] = (map[senderId] ?: 0) + 1
                    Log.d("UnreadMessages", "Sender: $senderId, Count: ${map[senderId]})" )
                }
                _unreadMesage.value = unread
                _unreadByUser.value = map
            }
    }


    fun markMessagesAsRead(senderId: String) {
        db.collection("messages")
            .whereEqualTo("recieverId", myID)
            .whereEqualTo("senderId", senderId)
            .whereEqualTo("read", false)
            .get()
            .addOnSuccessListener { snapshot ->
                snapshot.documents.forEach { it.reference.update("read", true) }
            }
    }

    fun registerUser() {
        val userMap = hashMapOf(
            "username" to username
        )
        db.collection("users").document(myID).set(userMap)
    }
}
