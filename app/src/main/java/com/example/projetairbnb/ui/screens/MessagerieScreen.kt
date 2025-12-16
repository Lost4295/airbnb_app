package com.example.projetairbnb.ui.screens

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.room.util.TableInfo
import com.example.projetairbnb.MainActivity
import com.example.projetairbnb.R
import com.example.projetairbnb.ui.components.MessageUser
import com.example.projetairbnb.ui.components.elements.UserRow
import com.example.projetairbnb.ui.components.footer.Footer
import com.example.projetairbnb.ui.theme.AirbnbTheme
import com.example.projetairbnb.ui.viewModels.ChatViewModel

@Composable
fun MessagerieScreen(
    viewModel: ChatViewModel,
    id: String,
    onClick: (String, String) -> Unit,
) {
    if (!MainActivity.hasNetwork) {
        Column(modifier = Modifier.fillMaxSize()) {

            Column(modifier = Modifier.padding(15.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painterResource(R.drawable.outline_frame_exclamation_24),
                        contentDescription = "No Network",
                        modifier = Modifier.size(150.dp)
                    )
                }
                Text(
                    text = "No network connection available.",
                    modifier = Modifier.padding(top = 8.dp),
                    fontSize = 50.sp
                )
            }
        }

        return
    }
    val users by viewModel.users.collectAsState()
    val unreadByUser by viewModel.unreadByUser.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.observeUsers()
    }
    LazyColumn {
        items(users) { user ->
            val cid = listOf(id, user.id).sorted().joinToString("_")
            Log.d("MessagerieScreen", "Computed conversation ID: $cid for user ID: ${user.id}")
            val unreadCount = unreadByUser[user.id] ?: -1
            UserRow(user, onClick = {
                viewModel.markMessagesAsRead(user.id)
                onClick(cid, user.id)
            }, unreadCount)
        }
    }
}


@Preview
@Composable
fun MessagerieScreenPreview() {
    val colors = AirbnbTheme.colors

    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = colors.surface
    ) {
        val users = listOf<MessageUser>(
            MessageUser("1", "Utilisateur 1"),
            MessageUser("2", "Utilisateur 2"),
            MessageUser("3", "Utilisateur 3"),
            MessageUser("4", "Utilisateur 4"),
            MessageUser("5", "Utilisateur 5"),
            MessageUser("6", "Utilisateur 6")
        )
        LazyColumn {
            items(users) { user ->
                UserRow(
                    user, unreadCount = 0,
                    onClick = { }
                )
            }
        }
    }
}

@Preview
@Composable
fun MessagerieScreenNoNetworkPreview() {
    val colors = AirbnbTheme.colors

    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = colors.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.surface)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = CenterHorizontally
        ) {
            Column(modifier = Modifier.padding(15.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painterResource(R.drawable.outline_frame_exclamation_24),
                        contentDescription = "No Network",
                        modifier = Modifier.size(150.dp)
                    )
                }
                Text(
                    text = "No network connection available.",
                    color = colors.textPrimary,
                    modifier = Modifier.padding(top = 8.dp),
                    fontSize = 50.sp
                )
            }

        }
    }
}





