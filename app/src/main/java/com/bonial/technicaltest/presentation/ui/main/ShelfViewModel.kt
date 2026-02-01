package com.bonial.technicaltest.presentation.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bonial.technicaltest.domain.error.DataError
import com.bonial.technicaltest.domain.usecase.GetFilteredBrochuresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


@HiltViewModel
class ShelfViewModel @Inject constructor(
    private val getFilteredBrochuresUseCase: GetFilteredBrochuresUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ShelfUiState>(ShelfUiState.Loading)
    val uiState = _uiState.asStateFlow()

    fun loadBrochures() {
        viewModelScope.launch {
            _uiState.value = ShelfUiState.Loading
            try {
                val brochures = getFilteredBrochuresUseCase()
                _uiState.value = ShelfUiState.Success(brochures)
            } catch (e: Throwable) {
                val message = when (e) {
                    DataError.Parsing -> "Data parsing error"
                    is DataError.Network -> "Network error (${e.code})"
                    else -> "Unknown error"
                }
                _uiState.value = ShelfUiState.Error(message)
            }
        }
    }
}
