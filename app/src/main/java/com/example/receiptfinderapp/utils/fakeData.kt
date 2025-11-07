package com.example.receiptfinderapp.utils


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.Color
import com.example.receiptfinderapp.R
import com.example.receiptfinderapp.ui.theme.eventPrimary

class OnBoarding(
    val title: Int,
    val description: Int,
    val icon: Any,
    val backgroundColor: Color
)

val fakeOnBoarding = listOf(
    OnBoarding(
        title = R.string.discover_delicious_meals,
        description = R.string.explore_description,
        icon = R.drawable.ic_chef_hat,
        backgroundColor = eventPrimary.copy(alpha = 0.8f),
    ),
    OnBoarding(
        title = R.string.save_your_favorites,
        description = R.string.keep_track_recipes,
        icon = Icons.Default.FavoriteBorder,
        backgroundColor = Color.Red.copy(alpha = 0.5f),
    ),
    OnBoarding(
        title = R.string.search_and_filter,
        description = R.string.find_meals,
        icon = Icons.Default.Search,
        backgroundColor = Color.Blue.copy(alpha = 0.8f),
    ),
)