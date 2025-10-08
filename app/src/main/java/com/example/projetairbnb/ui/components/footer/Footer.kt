package com.example.projetairbnb.ui.components.footer

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.viewModels.Destinations

@Composable
fun Footer(navController: NavController) {
    val selectedButton = remember { mutableIntStateOf(0) }

    NavigationBar {
        // Search Button
        NavigationBarItem(
            selected = selectedButton.intValue == 0,
            onClick = {
                selectedButton.intValue = 0
                navController.navigate(Destinations.HOMEPAGE)
            },
            icon = {
                Icon(
                    painterResource(R.drawable.search_icon),
                    contentDescription = "Search"
                )
            },
            label = { Text("Search") }
        )

        // Rent Button
        NavigationBarItem(
            selected = selectedButton.intValue == 1,
            onClick = {
                selectedButton.intValue = 1
                navController.navigate(Destinations.RENT_1)
            },
            icon = {
                Icon(
                    painterResource(R.drawable.access_hand_key_icon),
                    contentDescription = "Rent"
                )
            },
            label = { Text("Rent") }
        )

        // Messagerie Button
        NavigationBarItem(
            selected = selectedButton.intValue == 2,
            onClick = {
                selectedButton.intValue = 2
                navController.navigate(Destinations.MESSAGERIE)
            },
            icon = {
                Icon(
                    painterResource(R.drawable.envelope_line_icon),
                    contentDescription = "Messagerie"
                )
            },
            label = { Text("Messagerie") }
        )

        // Profile Button
        NavigationBarItem(
            selected = selectedButton.intValue == 3,
            onClick = {
                selectedButton.intValue = 3
                navController.navigate(Destinations.PROFILE)
            },
            icon = {
                Icon(
                    painterResource(R.drawable.profile_boy_icon),
                    contentDescription = "Profile"
                )
            },
            label = { Text("Profile") }
        )
    }
}

@Preview
@Composable
fun FooterPreview() {
    val navController = rememberNavController()
    Footer(navController = navController)
}