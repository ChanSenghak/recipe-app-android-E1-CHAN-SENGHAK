package com.example.receiptfinderapp.ui.screen.dashboard.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.receiptfinderapp.R
import com.example.receiptfinderapp.navigation.AppNavigation
import com.example.receiptfinderapp.ui.screen.component.XMealCard
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XText


private val EXTRA_LARGE_DP = 24.dp
private val SMALL_DP = 8.dp


@Composable
fun HomeScreen(navHostController: NavHostController) {

    val viewModel = hiltViewModel<HomeVM>()
    val viewState = viewModel.uiState.collectAsState()

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = Color(0xFFDADADA),
        topBar = {
            Column(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(vertical = 12.dp)
                    .background(Color.Transparent)
            ) {


                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = EXTRA_LARGE_DP),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        XText(
                            text = "Hello Food Lover!",
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        XText(
                            text = "Find your next meal inspiration...",
                            color = Color.Red,
                        )
                    }


                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                            .border(1.dp, Color(0xFFE0E0E0), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        XIcon(
                            R.drawable.ic_star,
                            modifier = Modifier.size(24.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))


                ElevatedCard(
                    onClick = { /* Navigate to search screen */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .padding(horizontal = EXTRA_LARGE_DP),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        XIcon(
                            R.drawable.ic_star,
                            modifier = Modifier.size(22.dp),
                            tint = Color(0xFF757575)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        XText(
                            text = "Search recipes...",
                            color = Color(0xFFAAAAAA),
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    ) { paddingValues ->

        LazyVerticalGrid(
            modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = EXTRA_LARGE_DP, top = 0.dp, end = EXTRA_LARGE_DP, bottom = EXTRA_LARGE_DP),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = {



                xLazyGridLabel("Meals Categories")


                item(span = { GridItemSpan(2) }) {
                    LazyRow(
                        modifier = Modifier.padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(SMALL_DP),
                        contentPadding = PaddingValues(start = 0.dp, top = 0.dp, end = 0.dp, bottom = 0.dp)
                    ) {
                        itemsIndexed(viewState.value.categoryLis) { index, item ->
                            FilterChip(
                                selected = index == selectedTabIndex,
                                onClick = {
                                    selectedTabIndex = index
                                    viewModel.filterMeals(item.id)
                                },
                                label = { XText(item.category ?: "NA", fontWeight = FontWeight.Medium) },
                                shape = RoundedCornerShape(50),
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = Color(0xFFEEEEEE),
                                    labelColor = Color(0xFF616161),
                                    selectedContainerColor = eventPrimary,
                                    selectedLabelColor = Color.White
                                ),
                                border = null,
                            )
                        }
                    }
                }


                item(span = { GridItemSpan(2) }) {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {


                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            XText(
                                text = stringResource(R.string.random_suggest),
                                color = Color.Black,
                                fontWeight = FontWeight.ExtraBold,
                            )
                            Spacer(Modifier.weight(1f))


                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(MaterialTheme.colorScheme.primary)
                                    .clickable { viewModel.makeRandomSuggestion() }
                                    .padding(horizontal = 16.dp, vertical = SMALL_DP)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    XText("Next", color = Color.White, fontWeight = FontWeight.SemiBold)
                                    Spacer(modifier = Modifier.width(5.dp))
                                    XIcon(
                                        R.drawable.ic_star,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))


                        Card(
                            onClick = {
                                navHostController.navigate(
                                    AppNavigation.Detail(viewState.value.mealSuggestion?.id ?: "0")
                                )
                            },
                            shape = RoundedCornerShape(20.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Box(contentAlignment = Alignment.BottomStart) {

                                XIcon(
                                    viewState.value.mealSuggestion?.mealThumb ?: "",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .clip(RoundedCornerShape(20.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                // Text Overlay
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color.Black.copy(alpha = 0.4f))
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                ) {
                                    XText(
                                        text = viewState.value.mealSuggestion?.meal ?: "Featured Meal",
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color.White,
                                    )
                                    XText(
                                        text = viewState.value.mealSuggestion?.category ?: "Category",
                                        color = Color.White.copy(alpha = 0.8f),
                                    )
                                }
                            }
                        }
                    }
                }


                xLazyGridLabel("Popular Meals")

                items(
                    count = viewState.value.mealList.size,
                    span = { GridItemSpan(1) }
                ) { index ->
                    val item = viewState.value.mealList[index]

                    XMealCard(
                        item,
                        onClick = {
                            navHostController.navigate(
                                AppNavigation.Detail(item.id ?: "0")
                            )
                        }
                    )
                }
            }
        )
    }
}

private fun LazyGridScope.xLazyGridLabel(label: String) = item(span = {
    GridItemSpan(2)
}) {
    XText(
        text = label,
        color = Color.Black,
        fontWeight = FontWeight.ExtraBold,
        modifier = Modifier.padding(
            top = EXTRA_LARGE_DP,
            bottom = SMALL_DP
        )
    )
}