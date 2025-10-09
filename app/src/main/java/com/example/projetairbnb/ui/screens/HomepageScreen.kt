package com.example.projetairbnb.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.ui.components.ApartmentList
import com.example.projetairbnb.ui.components.bars.FilterBar
import com.example.projetairbnb.ui.components.bars.SearchBar
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel


@Composable
fun HomepageScreen(viewModel: ApartmentViewModel) {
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
    HomepageScreen()
}