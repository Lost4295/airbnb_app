package com.example.projetairbnb.ui.screens

import AppDatabase
import androidx.compose.runtime.Composable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.components.ApartmentList
import com.example.projetairbnb.ui.components.bars.FilterBar
import com.example.projetairbnb.ui.components.bars.SearchBar
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel


@Composable
fun HomepageScreen(
    viewModel: ApartmentViewModel,
    db: AppDatabase, onClick: (Int) -> Unit,
    onSearch: () -> Unit,
    onRent: () ->Unit,
    onMessagerie: () ->Unit,
    onProfile: () ->Unit,
) {
    var searchQuery by remember { mutableStateOf("") }
    val colors = AirbnbTheme.colors

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
                FilterBar()
            }
        },
        bottomBar = {
            Footer(
                onSearchButton = onSearch,
                onRentButton = onRent,
                onMessagerieButton = onMessagerie,
                onProfileButton = onProfile
            )
        },
        containerColor = colors.background
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = colors.surface
        ) {
            val filteredApartments = viewModel.filteredApartments(searchQuery)
            ApartmentList(
                title = if (searchQuery.isEmpty()) "Explore" else "Results for \"$searchQuery\"",
                apartments = filteredApartments,
                onCLick = onClick
            )
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    var searchQuery by remember { mutableStateOf("") }
    val colors = AirbnbTheme.colors

    val previewApartments = listOf(
        ApartmentEntity(
            id = 1,
            title = "Cozy Apartment in Paris",
            description = "A lovely apartment",
            price = 120.0f,
            rating = 4.5f,
            images = listOf(),
            address = "123 Rue de Rivoli",
            city = "Paris",
            createdAt = 56265986259
        ),
        ApartmentEntity(
            id = 2,
            title = "Modern Loft in New York",
            description = "A stylish loft",
            price = 200.0f,
            rating = 4.8f,
            images = listOf(),
            address = "456 Broadway",
            city = "New York",
            createdAt = 87562598623
        )
    )

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
                FilterBar()
            }
        },
        bottomBar = {
            Footer(
                onSearchButton = {},
                onRentButton = {},
                onMessagerieButton = {},
                onProfileButton = {}
            )
        },
        containerColor = colors.background
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = colors.surface
        ) {
            ApartmentList(
                title = "Explore",
                apartments = previewApartments,
                onCLick = { }
            )
        }
    }
}