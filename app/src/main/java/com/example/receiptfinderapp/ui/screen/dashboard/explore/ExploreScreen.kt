package com.example.receiptfinderapp.ui.screen.dashboard.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.receiptfinderapp.ui.screen.component.XMealCard
import com.example.receiptfinderapp.ui.screen.dashboard.home.HomeVM
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XText
import com.example.receiptfinderapp.R


private val EXTRA_LARGE_DP = 24.dp
private val MEDIUM_DP = 16.dp
private val SMALL_DP = 8.dp
private const val MAX_TITLE_LENGTH = 15

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen() {


    val viewModel = hiltViewModel<HomeVM>()
    val viewState = viewModel.uiState.collectAsState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }


    val darkGrayBackground = Color(0xFF3A3A3A)

    Scaffold(
        containerColor = darkGrayBackground,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .statusBarsPadding()
                    .padding(
                        horizontal = EXTRA_LARGE_DP,
                        vertical = MEDIUM_DP,
                    )
            ) {
                // Main Title
                XText(
                    "Discover Recipes",
                    color = Color.Black,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 28.sp,
                )
                Spacer(modifier = Modifier.height(MEDIUM_DP))


                ElevatedCard(
                    onClick = { /* Navigate to search screen */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = Color(0xFFF0F0F0) // Slightly lighter than white header
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp) // Flat look
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        XIcon(
                            R.drawable.ic_star, // Placeholder icon
                            modifier = Modifier.size(22.dp),
                            tint = Color(0xFF757575)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        XText(
                            text = "Search thousands of recipes...",
                            color = Color(0xFFAAAAAA),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            modifier = Modifier
                .padding(top = paddingValues.calculateTopPadding())
                .fillMaxSize(),

            columns = GridCells.Fixed(3),


            contentPadding = PaddingValues(
                horizontal = EXTRA_LARGE_DP,
                vertical = MEDIUM_DP
            ),
            horizontalArrangement = Arrangement.spacedBy(SMALL_DP),
            verticalArrangement = Arrangement.spacedBy(MEDIUM_DP),
        ) {

            item(span = { GridItemSpan(3) }) {
                XText(
                    "Browse Categories",
                    color = Color.White, // Adjusted for dark background
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(bottom = SMALL_DP)
                )
            }


            item(span = {

                GridItemSpan(3)
            }) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(SMALL_DP),
                    modifier = Modifier.padding(bottom = MEDIUM_DP)
                ) {
                    itemsIndexed(viewState.value.categoryLis) { index, categoryItem ->
                        FilterChip(
                            selected = index == selectedTabIndex,
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = Color(0xFF4F4F4F), // Lighter dark gray for unselected
                                selectedContainerColor = eventPrimary,
                                labelColor = Color.White, // Adjusted for dark background
                                selectedLabelColor = Color.White
                            ),
                            onClick = {
                                selectedTabIndex = index
                                viewModel.filterMeals(categoryId = categoryItem.id)
                            },
                            label = {
                                XText(categoryItem.category ?: "NA", fontWeight = FontWeight.Medium)
                            }
                        )
                    }
                }
            }


            items(viewState.value.mealList.size) {
                val originalItem = viewState.value.mealList[it]


                val originalName = originalItem.meal
                val shortName = if (originalName.isNullOrBlank()) originalName else if (originalName.length > MAX_TITLE_LENGTH) {
                    originalName.substring(0, MAX_TITLE_LENGTH) + "..."
                } else {
                    originalName
                }


                val truncatedItem = originalItem.copy(
                    meal = shortName
                )

                XMealCard(
                    model = truncatedItem,
                )
            }
        }
    }
}