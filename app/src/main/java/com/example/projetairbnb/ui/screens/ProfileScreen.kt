package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.components.footer.Footer

@Composable
fun ProfileScreen(userData: Any?) {
    Scaffold(topBar = {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(text = "Profile", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold)
            Text(text = " ", fontSize = 40.sp, fontWeight = FontWeight.ExtraBold)
        }
    }, bottomBar = {
        Footer(
            onSearchButton = { },
            onRentButton = { },
            onMessagerieButton = { },
            onProfileButton = { }
        )
    }) { paddingValues ->

        Surface {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                if (userData !== null) {

                    Surface(
                        modifier = Modifier.padding(paddingValues),
                        shape = RoundedCornerShape(100.dp)
                    ) {
                        Image(
                            painterResource(R.drawable.ic_launcher_background),
                            contentDescription = null,
                            modifier = Modifier.size(150.dp)
                        )
                    }
                    Text("Firstname", modifier = Modifier.padding(15.dp), fontSize = 25.sp)
                    Text(
                        text = "City ° Country",
                        modifier = Modifier.padding(15.dp),
                        color = Color.Gray,
                        fontSize = 25.sp
                    )
                    Spacer(Modifier.padding(top = 65.dp))
                    Surface(
                        modifier = Modifier.padding(25.dp),
                        color = Color(0xFFFFC107),
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text(
                            text = "Se déconnecter",
                            color = Color.White,
                            modifier = Modifier.padding(20.dp),
                        )
                    }
                    Surface(
                        modifier = Modifier.padding(25.dp),
                        color = Color.Red,
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text(
                            text = "Supprimer le compte",
                            color = Color.White,
                            modifier = Modifier.padding(20.dp),
                        )
                    }
                } else {
                    Column(modifier = Modifier.padding(paddingValues)) {

                        Text(
                            text = "Vous n'êtes pas connecté. Merci de bien vouloir vous connecter.",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Normal
                        )
                        Surface(
                            modifier = Modifier.padding(25.dp),
                            color = Color.Blue,
                            shape = RoundedCornerShape(5.dp)
                        ) {
                            Text(
                                text = "Se connecter",
                                color = Color.White,
                                modifier = Modifier.padding(20.dp),
                            )
                        }
                    }
                }
            }

        }
    }
}

@Preview
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(true)
}

@Preview
@Composable
fun ProfileScreenDisconnectedPreview() {
    ProfileScreen(null)
}