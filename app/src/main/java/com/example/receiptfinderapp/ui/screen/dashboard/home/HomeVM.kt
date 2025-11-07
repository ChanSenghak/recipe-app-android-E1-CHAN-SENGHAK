package com.example.receiptfinderapp.ui.screen.dashboard.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.receiptfinderapp.data.model.CategoryModel
import com.example.receiptfinderapp.data.repository.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeVM @Inject constructor(
    private val receiptRepository: ReceiptRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeState())
    val uiState = _uiState.asStateFlow()

    /*
    * MARK - Init Func
    * */
    init {
        fetchCategory()
        fetchMeals()
    }

    private fun fetchMeals() {
        viewModelScope.launch {
            val result = receiptRepository.fetchMeals()
            _uiState.value = _uiState.value.copy(
                mealList = result
            )
            makeRandomSuggestion()
            getArea()
        }
    }


    private fun fetchCategory() {
        viewModelScope.launch {
            val allCategory = CategoryModel(id = "0", category = "All")
            val result = receiptRepository.fetchCategory().toMutableList()
            result.add(0, allCategory)
            _uiState.value = _uiState.value.copy(
                categoryLis = result
            )

        }
    }


    /*
    * MARK - Get Random Suggestion Meals
    * */
    fun makeRandomSuggestion() {
        val randomMeals = _uiState.value.mealList.random()
        _uiState.value = _uiState.value.copy(
            mealSuggestion = randomMeals
        )
    }

    /*
       * MARK - Get Area
       * */
    fun getArea() {
        val getListArea = _uiState.value.mealList.map { it.area ?: "" }.distinct()
        _uiState.value = _uiState.value.copy(
            listArea = getListArea
        )
    }

    fun filterMeals(categoryId: String? = null) {
        viewModelScope.launch {
            val convertId = categoryId?.toIntOrNull()
            convertId?.let { id ->
                if (id == 0) {
                    fetchMeals()
                }
                val result = receiptRepository.fetchMeals(categoryId = id)
                _uiState.value = _uiState.value.copy(
                    mealList = result
                )
            }
        }
    }
}