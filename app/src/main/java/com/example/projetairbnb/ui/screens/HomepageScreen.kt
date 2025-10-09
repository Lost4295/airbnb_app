package com.example.projetairbnb.ui.screens

import AppDatabase
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.ui.components.ApartmentList
import com.example.projetairbnb.ui.components.bars.FilterBar
import com.example.projetairbnb.ui.components.bars.SearchBar
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel


@Composable
fun HomepageScreen(viewModel: ApartmentViewModel,db:AppDatabase, onClick: (Int) -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column {
            Surface(color = Color.Gray) {

                SearchBar()
            }
            FilterBar()
            LazyColumn {
                items(2) {
                    ApartmentList(
                        apartments = viewModel.apartments,
                        onCLick = onClick
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column {
            Surface(color = Color.Gray) {

                SearchBar()
            }
            FilterBar()
            LazyColumn {
                items(6) {
                    ApartmentList(onCLick = {_->})
                }
            }
        }
    }
}