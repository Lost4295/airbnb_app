package com.example.projetairbnb

import AppDatabase
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.room.Room
import com.example.projetairbnb.ui.theme.ProjetAirBnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ApartmentViewModel by viewModels()
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "airbnb_database"
        ).build()

        enableEdgeToEdge()
        setContent {
            ProjetAirBnbTheme {
                NavGraph(viewModel,db)
            }
        }
    }
}