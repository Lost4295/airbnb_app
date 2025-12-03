package com.example.projetairbnb.ui.components

import com.google.firebase.Timestamp

data class ChatMessage(
    val id: String = "",      // optionnel, l’id du document Firestore
    val text: String = "",    // le contenu du message
    val senderId: String = "",// l’identifiant de l’utilisateur qui envoie le message
    val timestamp: Timestamp, // la date / heure d’envoi (millis depuis epoch)
    val senderName: String = "",
    val recieverId: String
)