package com.example.projetairbnb.repositories

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresExtension
import com.example.projetairbnb.MainActivity
import com.example.projetairbnb.ui.components.ChatMessage
import com.example.projetairbnb.ui.components.MessageUser
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FieldValue.serverTimestamp
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class FirebaseChatRepository : ChatInterface {
    private val db = Firebase.firestore
    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override suspend fun sendMessage(
        text: String,
        senderName: String,
        recieverId: String?,
        conversationId: String,
        myID: String,
    ) {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, message not sent.")
            throw NoNetworkException("No network available", null)
        }
        val message = hashMapOf(
            "id" to "id-${System.currentTimeMillis()}",
            "senderId" to myID, // Remplacez par l’ID
            "text" to text,
            "recieverId" to recieverId,
            "conversationId" to conversationId,
            "timestamp" to serverTimestamp(),
            "senderName" to senderName,
            "read" to false
        )
        db.collection("messages").add(message)


    }

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun observeUsers(id: String): Flow<List<MessageUser>> = callbackFlow {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, cannot observe users.")
            throw NoNetworkException("No network available", null)
        }
        val listener = db.collection("conversations").addSnapshotListener { snapshot, _ ->
            if (snapshot != null) {
                launch {
                    Log.d(
                        "FirebaseChatRepository",
                        "Conversation snapshot received with ${snapshot.size()} documents."
                    )
                    val list = snapshot.documents.map { doc ->
                        Log.d(
                            "FirebaseChatRepository",
                            "Processing conversation document: ${doc.id} with data: ${doc.data}"
                        )
                        if (doc.get("userIds") !is List<*>) {
                            Log.d(
                                "FirebaseChatRepository",
                                "Document ${doc.id} has invalid userIds field, skipping."
                            )
                            return@map null
                        } else if ((doc.get("userIds") as List<*>).size != 2) {
                            Log.d(
                                "FirebaseChatRepository",
                                "Document ${doc.id} does not have exactly 2 user IDs, skipping."
                            )
                            return@map null
                        }
                        val userIds = doc.get("userIds") as List<*>
                        Log.d("FirebaseChatRepository", "User IDs in conversation: $userIds")
                        if (!userIds.contains(id)) {
                            Log.d(
                                "FirebaseChatRepository",
                                "Current user ID $id not in conversation ${doc.id}, skipping."
                            )
                            return@map null
                        }
                        val otherUserId = userIds.first { it != id } as String
                        Log.d(
                            "FirebaseChatRepository",
                            "Fetching user document for other user ID: $otherUserId"
                        )
                        val userDoc = db.collection("users").document(otherUserId).get().await()

                        Log.d("FirebaseChatRepository", "Fetched user document: ${userDoc?.data}")
                        if (userDoc == null) {
                            Log.d(
                                "FirebaseChatRepository",
                                "User document for ID $otherUserId is null, skipping."
                            )
                            return@map null
                        }
                        MessageUser(
                            id = otherUserId,
                            username = userDoc.getString("username") ?: "",
                        )
                    }
                    trySend(list.filterNotNull())
                }
            }
        }
        awaitClose { listener.remove() }
    }


    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun markMessagesAsRead(senderId: String, recieverId: String) {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, cannot mark messages as read.")
            throw NoNetworkException("No network available", null)
        }
        db.collection("messages")
            .whereEqualTo("recieverId", recieverId)
            .whereEqualTo("senderId", senderId)
            .whereEqualTo("read", false)
            .get()
            .addOnSuccessListener { snapshot ->
                snapshot.documents.forEach { it.reference.update("read", true) }
            }
    }

    override fun registerUser(username: String, myID: String) {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, cannot register user.")
            throw NoNetworkException("No network available", null)
        }
        if (username.isBlank()) return
        db.collection("users").document(myID).update("username", username)
    }


    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun initChat(): Flow<List<ChatMessage>> =
        callbackFlow {
            if (!MainActivity.hasNetwork) {
                Log.d("FirebaseChatRepository", "No network available, cannot initialize chat.")
                throw NoNetworkException("No network available", null)
            }
            val test =
                db.collection("messages").orderBy("timestamp").addSnapshotListener { snapshot, _ ->
                    snapshot?.let { it ->
                        val messages = it.documents.map { doc ->
                            ChatMessage(
                                doc.getString("id") ?: "id-${doc.hashCode()}",
                                text = doc.getString("text") ?: "",
                                senderId = doc.getString("senderId") ?: "",
                                timestamp = doc.getTimestamp("timestamp") ?: Timestamp.now(),
                                senderName = doc.getString("senderName") ?: "None",
                                recieverId = doc.getString("recieverId") ?: "all"
                            )
                        }.sortedBy { it.timestamp }
                        trySend(messages)
                    }
                }
            awaitClose { test.remove() }
        }


    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override suspend fun observeUnreadMessages(recieverId: String): Flow<Map<String, Int>> =
        callbackFlow {
            if (!MainActivity.hasNetwork) {
                Log.d(
                    "FirebaseChatRepository",
                    "No network available, cannot observe unread messages."
                )
                throw NoNetworkException("No network available", null)
            }
            val listener = db.collection("messages")
                .whereEqualTo("recieverId", recieverId)
                .whereEqualTo("read", false)
                .addSnapshotListener { snapshot, _ ->
                    val map = mutableMapOf<String, Int>()
                    snapshot?.documents?.forEach { doc ->
                        val senderId = doc.getString("senderId") ?: return@forEach
                        map[senderId] = (map[senderId] ?: 0) + 1
                        Log.d("UnreadMessages", "Sender: $senderId, Count: ${map[senderId]})")
                    }
                    trySend(map)
                }
            awaitClose { listener.remove() }
        }

    override fun observeOtherUserTyping(
        conversationId: String,
        otherUserId: String
    ): Flow<Boolean> = callbackFlow {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, cannot observe typing status.")
            throw NoNetworkException("No network available", null)
        }
        val listener =
            db.collection("conversations")
                .document(conversationId)
                .collection("userIds")
                .document(otherUserId)
                .addSnapshotListener { snapshot, _ ->
                    trySend(snapshot?.getBoolean("isTyping") ?: false)
                }
        awaitClose { listener.remove() }
    }

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    fun createConversation(conversationId: String, userIds: List<String>) {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, cannot create conversation.")
            throw NoNetworkException("No network available", null)
        }
        val conversationData = hashMapOf(
            "userIds" to userIds
        )
        db.collection("conversations").document(conversationId).set(conversationData)
    }


    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override fun loadName(uid: String): Flow<String> = callbackFlow {
        if (!MainActivity.hasNetwork) {
            Log.d("FirebaseChatRepository", "No network available, cannot load user name.")
            throw NoNetworkException("No network available", null)
        }
        val listener = db.collection("users").document(uid)
            .addSnapshotListener { snapshot, _ ->
                val name = snapshot?.getString("username") ?: "Unknown"
                trySend(name)
            }
        awaitClose { listener.remove() }
    }
}