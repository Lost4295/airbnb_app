package com.example.projetairbnb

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

    val db = (application as AirbnbBdd).database

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetAirBnbTheme {
                NavGraph(viewModel,db)
            }
        }
    }
}
