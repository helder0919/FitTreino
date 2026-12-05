package com.example.fittreino.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittreino.data.LuizEdsonWorkoutEntity
import com.example.fittreino.data.repository.LuizEdsonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LuizEdsonWorkoutViewModel(private val repository: LuizEdsonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(LuizWorkoutUiState())
    val uiState: StateFlow<LuizWorkoutUiState> = _uiState.asStateFlow()

    init { loadWorkouts() }

    fun loadWorkouts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                _uiState.value = LuizWorkoutUiState(workouts = repository.getWorkouts())
            } catch (exception: Exception) {
                _uiState.value = LuizWorkoutUiState(errorMessage = "Não foi possível carregar os treinos locais.")
            }
        }
    }
}

data class LuizWorkoutUiState(
    val workouts: List<LuizEdsonWorkoutEntity> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
