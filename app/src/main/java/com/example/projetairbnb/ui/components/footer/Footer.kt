package com.example.projetairbnb.ui.components.footer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.R
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun Footer(
    onSearchButton: () -> Unit,
    onRentButton: () -> Unit,
    onMessagerieButton: () -> Unit,
    onProfileButton: () -> Unit,
    hasUnreadMessages: Boolean = false
) {
    val selectedButton = remember { mutableIntStateOf(0) }
    val displayName = Firebase.auth.currentUser?.displayName
    val firstName = displayName?.split(" ")?.firstOrNull()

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
                Box {

                    Icon(
                        painterResource(R.drawable.envelope_line_icon),
                        contentDescription = "Messagerie"
                    )
                    if (hasUnreadMessages) {
                        // Petit point rouge en haut à droite
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color.Red, shape = CircleShape)
                                .align(Alignment.TopEnd)
                                .offset(x = 4.dp, y = (-4).dp)
                        )
                    }
                }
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
            label = { Text(firstName ?: "Profile") }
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
        onProfileButton = {}
    )
}