package com.example.projetairbnb.ui.screens

import AppDatabase
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.projetairbnb.ui.components.bars.TopBar
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel

@Composable
fun MessagerieScreen(viewModel: ApartmentViewModel,
                     onSearch: () -> Unit,
                     onRent: () ->Unit,
                     onMessagerie: () ->Unit,
                     onProfile: () ->Unit,) {
    val colors = AirbnbTheme.colors

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {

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
            Text("Messagerie Screen")
        }
    }
}

@Preview
@Composable
fun MessagerieScreenPreview() {
    val colors = AirbnbTheme.colors

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier.background(colors.surface)
            ) {
                TopBar("Messagerie", false, {}){}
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


        }
    }
}

