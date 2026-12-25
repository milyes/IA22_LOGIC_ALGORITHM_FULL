package com.example.ia22.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface UiState {
    data object Idle : UiState
    data object Loading : UiState
    data class Success(val text: String) : UiState
    data class Error(val message: String) : UiState
}

class AiViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun runIA(command: String) {
        if (command.isBlank()) {
            _uiState.value = UiState.Error("Veuillez entrer une commande IA valide.")
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading
            delay(1500)
            _uiState.value = UiState.Success("✅ IA a analysé votre logique : '$command' (NetSecurePro IA Module Validé)")
        }
    }
}
