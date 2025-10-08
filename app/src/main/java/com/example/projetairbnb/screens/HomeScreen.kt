package com.example.projetairbnb.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.components.bars.BottomBar
import com.example.projetairbnb.components.bars.FilterBar
import com.example.projetairbnb.components.bars.SearchBar


@Composable
fun HomeScreen() {
    Surface (modifier = Modifier.fillMaxSize()){
        Column {

            SearchBar()
            FilterBar()
// ApartmentList()
// ApartmentList()
// ApartmentList()
            BottomBar()
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}