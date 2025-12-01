package com.example.projetairbnb.ui.screens

import AppDatabase
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ApartmentViewModel
import com.example.projetairbnb.ui.viewModels.Destinations
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun ProfileScreen(viewModel: ApartmentViewModel,
                  navController: NavController,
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
            val userId = Firebase.auth.currentUser?.uid
            val displayName = Firebase.auth.currentUser?.displayName
            val firstName = displayName?.split(" ")?.firstOrNull()
            val lastname = displayName?.split(" ")?.lastOrNull()
            val email = Firebase.auth.currentUser?.email

            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("User Id : $userId")
                Text("Email : $email")
                Text("Firstname : $firstName")
                Text("Lastname : $lastname")

                Button(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                ) {
                    Text(text = "Change password")
                }

                Button(
                    onClick = {
                        Firebase.auth.signOut()
                        navController.navigate(Destinations.AUTH) {
                            popUpTo("auth") { inclusive = true }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                ) {
                    Text(text = "Sign Out", color = Color.White)
                }
            }
        }
    }
}