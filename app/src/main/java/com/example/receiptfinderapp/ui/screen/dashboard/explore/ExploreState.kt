package com.example.receiptfinderapp.ui.screen.dashboard.explore

import androidx.compose.runtime.Stable
import com.example.receiptfinderapp.data.model.CategoryModel
import com.example.receiptfinderapp.data.model.MealsModel

@Stable
data class ExploreState(
    val mealList: List<MealsModel> = emptyList(),
    val categoryLis: List<CategoryModel> = emptyList(),
    val mealSuggestion: MealsModel? = null,
    val listArea: List<String> = emptyList()
)

