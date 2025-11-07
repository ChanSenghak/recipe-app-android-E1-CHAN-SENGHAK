package com.example.receiptfinderapp.ui.screen.dashboard.explore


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
class ExploreVM @Inject constructor(
    private val receiptRepository: ReceiptRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ExploreState())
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