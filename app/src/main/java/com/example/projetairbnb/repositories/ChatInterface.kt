package com.example.projetairbnb.repositories

import androidx.compose.runtime.snapshots.SnapshotId
import com.example.projetairbnb.ui.components.ChatMessage
import com.example.projetairbnb.ui.components.MessageUser
import kotlinx.coroutines.flow.Flow

interface ChatInterface {
    suspend fun sendMessage(
        text: String,
        senderName: String = "",
        recieverId: String? = null,
        conversationId: String,
        myID: String,
    )
    fun markMessagesAsRead(senderId: String, recieverId: String)
    fun registerUser(username: String, myID: String)
    fun initChat(): Flow<List<ChatMessage>>
    suspend fun observeUnreadMessages(recieverId: String): Flow<Map<String, Int>>
    fun observeOtherUserTyping(conversationId: String, otherUserId: String): Flow<Boolean>
    fun observeUsers(username: String): Flow<List<MessageUser>>
    fun loadName(uid: String): Flow<String>
}