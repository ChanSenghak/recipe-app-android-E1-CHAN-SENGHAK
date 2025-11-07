package com.example.receiptfinderapp.ui.screen.dashboard

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.receiptfinderapp.navigation.AppNavigation
import com.example.receiptfinderapp.navigation.goToDetail
import com.example.receiptfinderapp.navigation.goToExplore
import com.example.receiptfinderapp.navigation.goToFavorite
import com.example.receiptfinderapp.navigation.goToHome

@Composable
fun DashboardScreen() {
    val navController = rememberNavController()

    val items = listOf(
        AppNavigation.Home,
        AppNavigation.Explore,
        AppNavigation.Favorite
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentDestination =
                    navController.currentBackStackEntryAsState().value?.destination?.route

                items.forEach { destination ->
                    NavigationBarItem(
                        selected = currentDestination == destination::class.qualifiedName,
                        onClick = { navController.navigate(destination) },
                        label = { Text(destination::class.simpleName ?: "") },
                        icon = {
                            Icon(
                                imageVector = when (destination) {
                                    is AppNavigation.Home -> Icons.Default.Home
                                    is AppNavigation.Explore -> Icons.Default.Search
                                    is AppNavigation.Favorite -> Icons.Default.Favorite
                                    else -> Icons.Default.Home
                                },
                                contentDescription = null
                            )
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppNavigation.Home,
            modifier = Modifier.padding(innerPadding)
        ) {
            goToHome(navController)
            goToExplore()
            goToFavorite()
            goToDetail(navController)
        }
    }
}
