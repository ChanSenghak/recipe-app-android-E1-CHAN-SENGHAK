package com.example.receiptfinderapp.ui.screen.detail

import com.example.receiptfinderapp.data.model.MealsModel

data class DetailState(
    val loading: Boolean = false,
    val meal: MealsModel = MealsModel()
)
