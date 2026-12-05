package com.example.fittreino.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittreino.data.api.HelderViniciusPostResponse
import com.example.fittreino.data.repository.HelderViniciusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HelderViniciusPostViewModel(private val repository: HelderViniciusRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HelderPostUiState())
    val uiState: StateFlow<HelderPostUiState> = _uiState.asStateFlow()

    init { loadPosts() }

    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = HelderPostUiState(isLoading = true)
            try {
                _uiState.value = HelderPostUiState(posts = repository.getPosts().take(5))
            } catch (exception: Exception) {
                _uiState.value = HelderPostUiState(errorMessage = "Não foi possível carregar os dados da API.")
            }
        }
    }
}

data class HelderPostUiState(
    val posts: List<HelderViniciusPostResponse> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
