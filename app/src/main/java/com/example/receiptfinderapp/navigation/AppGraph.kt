package com.example.receiptfinderapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
// FIX: Changed bare import to fully qualified import
import com.example.receiptfinderapp.ui.screen.detail.DetailScreen
import com.example.receiptfinderapp.ui.screen.dashboard.DashboardScreen
import com.example.receiptfinderapp.ui.screen.dashboard.explore.ExploreScreen
import com.example.receiptfinderapp.ui.screen.dashboard.favorite.FavoriteScreen
import com.example.receiptfinderapp.ui.screen.dashboard.home.HomeScreen
import com.example.receiptfinderapp.ui.screen.onboarding.OnBoardingScreen
import kotlinx.serialization.Serializable


sealed class AppNavigation {
    @Serializable
    data object OnBoarding : AppNavigation()

    @Serializable
    data object Dashboard : AppNavigation()

    @Serializable
    data object Home : AppNavigation()

    @Serializable
    data object Explore : AppNavigation()

    @Serializable
    data object Favorite : AppNavigation()

    @Serializable
    data class Detail(val id: String) : AppNavigation()
}

fun NavGraphBuilder.goToOnBoarding(navHostController: NavHostController) =
    composable<AppNavigation.OnBoarding> {
        OnBoardingScreen(navHostController)
    }

fun NavGraphBuilder.goToDashBoard() =
    composable<AppNavigation.Dashboard> {
        DashboardScreen()
    }

fun NavGraphBuilder.goToHome(navHostController: NavHostController) =
    composable<AppNavigation.Home> { HomeScreen(navHostController) }

fun NavGraphBuilder.goToExplore() = composable<AppNavigation.Explore> { ExploreScreen() }
fun NavGraphBuilder.goToFavorite() = composable<AppNavigation.Favorite> { FavoriteScreen() }
fun NavGraphBuilder.goToDetail(navHostController: NavHostController) =
    composable<AppNavigation.Detail> { DetailScreen(navHostController) }

@Composable
fun RootNavGraph(navHostController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navHostController,
        startDestination = AppNavigation.Dashboard
    ) {
        goToOnBoarding(navHostController)
        goToDashBoard()
    }
}