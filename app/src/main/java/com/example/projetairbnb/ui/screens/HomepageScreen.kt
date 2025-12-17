package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projetairbnb.bdd.entity.ApartmentEntity
import com.example.projetairbnb.ui.components.ApartmentList
import com.example.projetairbnb.ui.components.bars.topbars.FilterBar
import com.example.projetairbnb.ui.components.bars.topbars.SearchBar
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.ImageViewModel


@Composable
fun HomepageScreen(
    viewModel: ApartmentViewModel,
    onClick: (Int) -> Unit,
    searchQuery: String,
    imageViewModel: ImageViewModel
) {
    // Utiliser la fonction de filtrage du ViewModel
    val filteredApartments = viewModel.filteredApartments(searchQuery)
    LaunchedEffect(Unit){
        viewModel.loadApartments()
    }
    
    // Observer les états du ViewModel
    val isLoading = viewModel.isLoading.value
    val error = viewModel.error.value

    Box(modifier = Modifier.fillMaxSize()) {
        if (isLoading) {
            // Afficher un indicateur de chargement centré
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                // Afficher le message d'erreur si présent
                error?.let { errorMessage ->
                    Text(
                        text = errorMessage,
                        color = if (errorMessage.contains("succès")) Color.Green else Color.Red,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        textAlign = TextAlign.Center
                    )
                }
                
                ApartmentList(
                    title = if (searchQuery.isEmpty()) "Explore" else "Results for \"$searchQuery\"",
                    apartments = filteredApartments,
                    onCLick = onClick,
                    imageViewModel = imageViewModel
                )
            }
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
            createdAt = 56265986259,
            host="host123"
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
            createdAt = 87562598623,
            host="host123"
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
                onCLick = { },
                imageViewModel = viewModel()
            )
        }
    }
}