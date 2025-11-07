package com.example.receiptfinderapp.x_component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import com.example.receiptfinderapp.ui.theme.eventPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun XTopBar() {
    TopAppBar(
        title = { },
        actions = {
            XIcon(icon = Icons.Default.Notifications, tint = eventPrimary)
        },
        navigationIcon = {

        }
    )
}