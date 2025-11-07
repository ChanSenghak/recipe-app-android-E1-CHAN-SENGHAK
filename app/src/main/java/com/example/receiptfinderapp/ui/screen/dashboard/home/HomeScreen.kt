package com.example.receiptfinderapp.ui.screen.dashboard.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableChipColors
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
import androidx.navigation.compose.rememberNavController
import com.example.receiptfinderapp.x_component.XPadding
import com.example.receiptfinderapp.R
import com.example.receiptfinderapp.navigation.AppNavigation
import com.example.receiptfinderapp.ui.screen.component.XMealCard
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XText
import java.util.logging.Filter
import kotlin.text.get


@Composable
fun HomeScreen(navHostController: NavHostController) {

    /*
    * MARK - Properties
    * */
    val viewModel = hiltViewModel<HomeVM>()
    val viewState = viewModel.uiState.collectAsState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    /*
    * MARK - Content
    * */
    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(
                        horizontal = XPadding.extraLarge,
                    )
            ) {
                XText("Hello Food Lovers!", color = Color.Black, fontWeight = FontWeight.SemiBold)
                XText("What would you like to cook today?", color = Color.Black)

            }
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
            columns = GridCells.Fixed(4),
            content = {

                item(span = {
                    GridItemSpan(4)
                }) {
                    Column(
                        modifier = Modifier
                            .padding(horizontal = XPadding.extraLarge)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            XText(text = stringResource(R.string.random_suggest))
                            Box(
                                modifier = Modifier
                                    .border(
                                        width = 1.dp,
                                        color = Color.Black,
                                        shape = RoundedCornerShape(10.dp)
                                    )
                                    .clickable {
                                        viewModel.makeRandomSuggestion()
                                    }
                                    .padding(10.dp)
                            ) {
                                Row {
                                    XIcon(
                                        R.drawable.ic_star,
                                        tint = Color.Black,
                                        modifier = Modifier.size(25.dp)
                                    )
                                    Spacer(modifier = Modifier.width(XPadding.medium))
                                    XText("Next")
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            contentAlignment = Alignment.BottomStart,
                        ) {
                            XIcon(
                                viewState.value.mealSuggestion?.mealThumb ?: "NA",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .clip(shape = RoundedCornerShape(25.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Column(
                                modifier = Modifier.padding(
                                    horizontal = XPadding.extraLarge,
                                    vertical = 20.dp
                                )
                            ) {
                                XText(
                                    viewState.value.mealSuggestion?.meal ?: "NA",
                                    color = Color.White
                                )

                                XText(
                                    viewState.value.mealSuggestion?.category ?: "NA",
                                    color = Color.White
                                )

                            }
                        }
                    }
                }
                xLazyGridLabel("Cuisines")
                items(
                    viewState.value.listArea.size,
                    span = {
                        GridItemSpan(2)
                    }
                ) {
                    val item = viewState.value.listArea[it]
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .padding(XPadding.medium)
                            .clip(RoundedCornerShape(15.dp))
                            .background(color = eventPrimary)
                            .fillMaxWidth()
                            .padding(
                                vertical = 50.dp,
                                horizontal = XPadding.extraLarge
                            )
                    ) {
                        XText(item, color = Color.White)
                    }
                }
                xLazyGridLabel("Categories")
                item(span = {
                    GridItemSpan(4)
                }) {
                    LazyRow {
                        itemsIndexed(viewState.value.categoryLis) { index, it ->
                            val categoryItem = viewState.value.categoryLis[index]
                            FilterChip(
                                modifier = Modifier.padding(horizontal = XPadding.medium),
                                selected = index == selectedTabIndex,
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = eventPrimary,
                                    disabledSelectedContainerColor = Color.LightGray,
                                    disabledLabelColor = Color.Black,
                                    labelColor = Color.Black,
                                    selectedLabelColor = Color.White
                                ),
                                onClick = {
                                    selectedTabIndex = index
                                    viewModel.filterMeals(categoryId = categoryItem.id)
                                },
                                label = {
                                    XText(categoryItem.category ?: "NA")
                                }
                            )
                        }
                    }
                }
                xLazyGridLabel("Popular Meals")
                items(span = {
                    GridItemSpan(2)
                }, count = viewState.value.mealList.size) {
                    val item = viewState.value.mealList[it]
                    XMealCard(item, onClick = {
                        navHostController.navigate(AppNavigation.Detail(item.id ?: "0"))
                    })
                }

            },
        )
    }
}


private fun LazyGridScope.xLazyGridLabel(label: String) = item(span = {
    GridItemSpan(4)
}) {
    XText(
        label,
        color = Color.Black,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(
            horizontal = XPadding.extraLarge,
            vertical = XPadding.medium
        )
    )
}