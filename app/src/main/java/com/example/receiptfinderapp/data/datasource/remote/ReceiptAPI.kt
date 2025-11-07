package com.example.receiptfinderapp.data.datasource.remote

import com.example.receiptfinderapp.data.model.CategoryModel
import com.example.receiptfinderapp.data.model.MealsModel
import retrofit2.http.GET
import retrofit2.http.Query

interface ReceiptAPI {

    @GET("/meals")
    suspend fun fetchMeals(
        @Query("_page") page: Int = 1,
        @Query("_limit") limit: Int = 15,
        @Query("categoryId") categoryId: Int? = null,
        @Query("id") id: String? = null
    ): List<MealsModel>


    @GET("/categories")
    suspend fun fetchCategory(
    ): List<CategoryModel>
}