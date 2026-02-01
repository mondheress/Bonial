package com.bonial.technicaltest.presentation.ui.main

import com.bonial.technicaltest.domain.model.Brochure

sealed class ShelfUiState {
    object Loading : ShelfUiState()
    data class Success(val list: List<Brochure>) : ShelfUiState()
    data class Error(val message: String) : ShelfUiState()
}