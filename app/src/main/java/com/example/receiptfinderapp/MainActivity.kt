package com.example.receiptfinderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.receiptfinderapp.navigation.RootNavGraph
import com.example.receiptfinderapp.ui.screen.dashboard.explore.ExploreScreen
import com.example.receiptfinderapp.ui.screen.dashboard.favorite.FavoriteScreen
import com.example.receiptfinderapp.ui.screen.dashboard.home.HomeScreen
import com.example.receiptfinderapp.ui.screen.onboarding.OnBoardingScreen
import com.example.receiptfinderapp.ui.theme.ReceiptFinderAppTheme
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReceiptFinderAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    OnBoardingScreen()
                    RootNavGraph()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ReceiptFinderAppTheme {
        Greeting("Android")
    }
}