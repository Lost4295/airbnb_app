package com.example.projetairbnb

import AppDatabase
import RetrofitInstance
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.room.Room
import com.example.projetairbnb.ui.theme.ProjetAirBnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ChatViewModel
import com.example.projetairbnb.ui.viewModels.MessagesUserViewModel


class MainActivity : ComponentActivity() {
    private lateinit var viewModel: ApartmentViewModel

    private lateinit var db: AppDatabase

    private lateinit var chatViewModel: ChatViewModel
    private lateinit var userViewModel: MessagesUserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "airbnb_database"
        )
            .fallbackToDestructiveMigration(true) // ← supprime et recrée la DB si version change 
            .build()

        viewModel = ApartmentViewModel(
            dao = db.apartmentDao(),
            apiService = RetrofitInstance.apartmentApi,
            context = applicationContext
        )

        chatViewModel = ChatViewModel()

        userViewModel = MessagesUserViewModel(chatViewModel.myName)

        userViewModel.registerUser(
            id = chatViewModel.myID,
            username = chatViewModel.myName
        )

        enableEdgeToEdge()
        setContent {
            ProjetAirBnbTheme {
                NavGraph(
                    viewModel =viewModel,
                    db = db,
                    chatViewModel = chatViewModel,
                    userViewModel = userViewModel
                )
            }
        }
    }
}
