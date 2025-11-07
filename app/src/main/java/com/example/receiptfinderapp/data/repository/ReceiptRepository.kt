package com.example.receiptfinderapp.data.repository

import com.example.receiptfinderapp.data.datasource.remote.ReceiptAPI
import com.example.receiptfinderapp.data.model.CategoryModel
import com.example.receiptfinderapp.data.model.MealsModel
import javax.inject.Inject

interface ReceiptRepository {
    suspend fun fetchMeals(
        categoryId: Int? = null,
        page: Int = 1,
        limit: Int = 15,
        id: String? = null,
    ): List<MealsModel>

    suspend fun fetchCategory(): List<CategoryModel>
}

class ReceiptRepositoryImpl @Inject constructor(
    private val receiptApi: ReceiptAPI
) : ReceiptRepository {
    override suspend fun fetchMeals(
        categoryId: Int?,
        page: Int,
        limit: Int,
        id: String?
    ): List<MealsModel> {
        val result = receiptApi.fetchMeals(
            categoryId = categoryId,
            limit = limit,
            page = page,
            id = id
        )
        try {
            return result
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return result
    }

    override suspend fun fetchCategory(): List<CategoryModel> {
        val result = receiptApi.fetchCategory()
        try {
            return result
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return result
    }

}