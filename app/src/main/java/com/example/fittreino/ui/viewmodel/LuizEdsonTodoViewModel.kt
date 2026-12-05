package com.example.fittreino.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittreino.data.api.LuizEdsonTodoResponse
import com.example.fittreino.data.repository.LuizEdsonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LuizEdsonTodoViewModel(private val repository: LuizEdsonRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(LuizTodoUiState())
    val uiState: StateFlow<LuizTodoUiState> = _uiState.asStateFlow()

    init { loadTodos() }

    fun loadTodos() {
        viewModelScope.launch {
            _uiState.value = LuizTodoUiState(isLoading = true)
            try {
                _uiState.value = LuizTodoUiState(todos = repository.getTodos().take(5))
            } catch (exception: Exception) {
                _uiState.value = LuizTodoUiState(errorMessage = "Não foi possível carregar os dados da API.")
            }
        }
    }
}

data class LuizTodoUiState(
    val todos: List<LuizEdsonTodoResponse> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
