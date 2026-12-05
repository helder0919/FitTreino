package com.example.fittreino.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittreino.data.HelderViniciusMealEntity
import com.example.fittreino.data.repository.HelderViniciusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HelderViniciusMealViewModel(private val repository: HelderViniciusRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HelderMealUiState())
    val uiState: StateFlow<HelderMealUiState> = _uiState.asStateFlow()

    init { loadMeals() }

    fun loadMeals() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                _uiState.value = HelderMealUiState(meals = repository.getMeals())
            } catch (exception: Exception) {
                _uiState.value = HelderMealUiState(errorMessage = "Não foi possível carregar as refeições locais.")
            }
        }
    }
}

data class HelderMealUiState(
    val meals: List<HelderViniciusMealEntity> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
