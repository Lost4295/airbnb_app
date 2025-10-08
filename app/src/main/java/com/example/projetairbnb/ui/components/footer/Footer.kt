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
import com.example.projetairbnb.R

@Composable
fun Footer(
    onSearchButton: () -> Unit,
    onRentButton: () -> Unit,
    onMessagerieButton: () -> Unit,
    onProfileButton: () -> Unit,
) {
    val selectedButton = remember { mutableIntStateOf(0) }

    NavigationBar {
        // Search Button
        NavigationBarItem(
            selected = selectedButton.intValue == 0,
            onClick = {
                selectedButton.intValue = 0
                onSearchButton()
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
                onRentButton()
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
                onMessagerieButton()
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
                onProfileButton()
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
    Footer(
        onSearchButton = {},
        onRentButton = {},
        onMessagerieButton = {},
        onProfileButton= {}
    )
}