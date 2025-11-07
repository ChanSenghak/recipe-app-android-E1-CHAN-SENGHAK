package com.example.receiptfinderapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CategoryModel(
    val category: String? = null,
    val categoryDescription: String? = null,
    val categoryThumb: String? = null,
    val id: String? = null
)