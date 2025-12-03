package com.example.projetairbnb.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.RemoteInput
import android.util.Log
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.viewModelScope
import com.example.projetairbnb.MainActivity.Companion.isVisible
import com.example.projetairbnb.service.NotificationData
import com.google.firebase.firestore.FieldValue.serverTimestamp
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

class NotificationReceiver : BroadcastReceiver() {


    private val ioScope = CoroutineScope(kotlinx.coroutines.Dispatchers.IO)

    override fun onReceive(context: Context, intent: Intent) {
        // Récupère le texte envoyé depuis la notif
        if (isVisible) return
        val replyText = RemoteInput.getResultsFromIntent(intent)
            ?.getCharSequence("key_text_reply")
            ?.toString()

        // Tu peux récupérer l'ID de conversation pour savoir où envoyer le message
        val recieverId = intent.getStringExtra("recieverId")
        val myID = intent.getStringExtra("myID") ?: return
        val conversationId = intent.getStringExtra("conversationId") ?: return
        val senderName = intent.getStringExtra("senderName") ?: "Unknown"
        if (!replyText.isNullOrEmpty() && recieverId != null) {
            Log.d("NotifReply", "Réponse reçue: $replyText pour conversation $recieverId")

            val sentText = replyText.trim()
            if (sentText.isEmpty()) return
            val message = hashMapOf(
                "id" to "id-${System.currentTimeMillis()}",
                "senderId" to myID, // Remplacez par l’ID
                "text" to sentText,
                "recieverId" to recieverId,
                "conversationId" to conversationId,
                "timestamp" to serverTimestamp(),
                "senderName" to senderName,
                "read" to false
            )
            val db = FirebaseFirestore.getInstance()
            db.collection("messages").add(message)
            Log.d("ChatViewModel", "Sending notification to $conversationId")
            if (!isVisible) {
                ioScope.launch {
                    try {
                        RetrofitInstance.notificationApi.sendNotification(
                            NotificationData(
                                sender = senderName,
                                receiver = conversationId,
                                text = sentText,
                                senderId = myID
                            )
                        )
                    } catch (e: Exception) {
                        Log.e("NotifReply", "Erreur en envoyant la notif", e)
                    }
                }
            }
            val notificationId = intent.getIntExtra("notificationId", -1)
            Log.d("NotifReply", "Annulation de la notification avec ID: $notificationId")
            if (notificationId != -1) {
                try {
                    val manager = NotificationManagerCompat.from(context)
                    manager.cancel(notificationId)
                    Log.d("NotifReply", "Notification annulée")
                } catch (e: Exception) {
                    Log.e("NotifReply", "Erreur en annulant la notification", e)
                }
            }
        }
    }
}
