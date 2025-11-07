package com.example.receiptfinderapp.ui.screen.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.receiptfinderapp.data.repository.ReceiptRepository
import com.example.receiptfinderapp.navigation.AppNavigation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class DetailVM @Inject constructor(
    private val receiptRepository: ReceiptRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    /*
    * MARK - Properties
    * */
    private val _uiState = MutableStateFlow(DetailState())
    val uiState = _uiState.asStateFlow()
    val routeArgument = savedStateHandle.toRoute<AppNavigation.Detail>()

    /*
    * MARK - Init Func
    * */
    init {
        fetchMeals()
    }

    private fun fetchMeals() {
        viewModelScope.launch {
            val result = receiptRepository.fetchMeals(id = routeArgument.id).firstOrNull()
            result?.let {
                _uiState.value = _uiState.value.copy(
                    meal = result
                )
            }
        }
    }

}