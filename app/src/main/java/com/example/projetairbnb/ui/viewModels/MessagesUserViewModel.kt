package com.example.projetairbnb.ui.viewModels

import androidx.lifecycle.ViewModel
import com.example.projetairbnb.MessageUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class MessagesUserViewModel (
    username: String
): ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    private val _users = MutableStateFlow<List<MessageUser>>(emptyList())
    val users = _users.asStateFlow()

    init {
        observeUsers(username)
    }

    private fun observeUsers(username: String) {
        db.collection("users").addSnapshotListener { snapshot, _ ->
            if (snapshot != null) {
                val list = snapshot.documents.map { doc ->
                    if (doc.getString("username")== username){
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
    fun registerUser(id: String, username: String) {
        val userMap = hashMapOf(
            "username" to username
        )
        db.collection("users").document(id).set(userMap)
    }
}
