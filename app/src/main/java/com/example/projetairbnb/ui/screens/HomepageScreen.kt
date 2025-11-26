package com.example.projetairbnb.ui.screens

import AppDatabase
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.ui.components.ApartmentList
import com.example.projetairbnb.ui.components.bars.FilterBar
import com.example.projetairbnb.ui.components.bars.SearchBar
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel


@Composable
fun HomepageScreen(viewModel: ApartmentViewModel, db:AppDatabase, onClick: (Int) -> Unit) {
    var value by remember { mutableStateOf("") }
    Scaffold(
        topBar = {
            Column {
                Surface(color = Color.Gray) {
                    SearchBar(value) { value = it }
                }
                FilterBar()
            }
        },
        bottomBar = { Footer(
            onSearchButton = {},
            onRentButton = {},
            onMessagerieButton = {},
            onProfileButton = {}
        ) }

    )
    { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            val filteredApartments = viewModel.filteredApartments(value)
            ApartmentList(
                title = if (value.isEmpty()) "All Apartments" else "Results for \"$value\"",
                apartments = filteredApartments,
                onCLick = onClick
            )
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    var text by remember { mutableStateOf("Preview") }

    Scaffold(
        topBar = {
            Column {
                Surface(color = Color.Gray) {
                    SearchBar(text) { text = it }

                }
                FilterBar()
            }
        },
        bottomBar = { Footer(
            onSearchButton = {},
            onRentButton = {},
            onMessagerieButton = {},
            onProfileButton = {}
        ) }

    )
    { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn {
                items(6) {
                    ApartmentList(onCLick = { _ -> })
                }
            }
        }
    }
}