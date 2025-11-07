package com.example.receiptfinderapp.ui.screen.dashboard.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.receiptfinderapp.ui.screen.component.XMealCard
import com.example.receiptfinderapp.ui.screen.dashboard.home.HomeVM
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.x_component.XPadding
import com.example.receiptfinderapp.x_component.XText

@Composable
fun ExploreScreen() {

    /*
    * MARK - Properties
    * */
    val viewModel = hiltViewModel<HomeVM>()
    val viewState = viewModel.uiState.collectAsState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(
                        horizontal = XPadding.extraLarge,
                        vertical = XPadding.extraLarge,
                    )
            ) {
                XText(
                    "Explore By Categories",
                    color = Color.Black,
                    fontWeight = FontWeight.SemiBold
                )


            }
        }
    ) {
        LazyVerticalGrid(
            modifier = Modifier
                .padding(top = it.calculateTopPadding()),
            columns = GridCells.Fixed(2),
        ) {
            item(span = {
                GridItemSpan(2)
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
            items(viewState.value.mealList.size) {
                val item = viewState.value.mealList[it]
                XMealCard(
                    model = item
                )
            }
        }
    }
}