package com.example.projetairbnb.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projetairbnb.ui.components.bars.topbars.BaseTopBar
import com.example.projetairbnb.ui.viewModels.SettingsViewModel


@Composable
fun SettingScreen(
    viewModel: SettingsViewModel,
    onBack: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Gray
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            BaseTopBar(
                title = "Settings",
                showBackButton = true,
                onBackClick = onBack,
                showSettingButton = false
            )
            Spacer(modifier = Modifier.size(50.dp))

            Switch(
                checked = viewModel.isDarkMode.collectAsState().value,
                onCheckedChange = {viewModel.toogleDarkMode(!viewModel.isDarkMode.value)},
            )
        }
    }
}


@Preview
@Composable
fun SettingScreenPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.Gray
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            BaseTopBar(
                title = "Settings",
                showBackButton = true,
                onBackClick = {  }
            )
            Spacer(modifier = Modifier.size(150.dp))
            Switch(
                checked = false,
                onCheckedChange = {},
            )
        }
    }
}