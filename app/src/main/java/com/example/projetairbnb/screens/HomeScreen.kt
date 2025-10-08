package com.example.projetairbnb.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.components.ApartmentList
import com.example.projetairbnb.components.bars.FilterBar
import com.example.projetairbnb.components.bars.SearchBar


@Composable
fun HomeScreen() {
    Surface (modifier = Modifier.fillMaxSize()){
        Column {
            Surface (color = Color.Gray){

            SearchBar()
            }
            FilterBar()
            ApartmentList()
            ApartmentList()
            ApartmentList()
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}