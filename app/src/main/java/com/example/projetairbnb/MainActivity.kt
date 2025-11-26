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
    private lateinit var viewModel: ApartmentViewModel

    private lateinit var db:AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        db = (application as AirbnbBdd).database

        viewModel = ApartmentViewModel(db.apartmentDao())
        enableEdgeToEdge()
        setContent {
            ProjetAirBnbTheme {
                NavGraph(viewModel,db)
            }
        }
    }
}
