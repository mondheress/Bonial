package com.bonial.technicaltest.presentation.ui.main

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.bonial.technicaltest.domain.model.BrochureType
import com.bonial.technicaltest.presentation.ui.main.components.BrochureCard

@Composable
fun ShelfScreen(viewModel: ShelfViewModel) {
    LaunchedEffect(Unit) {
        viewModel.loadBrochures()
    }
    val state by viewModel.uiState.collectAsState()
    val configuration = LocalConfiguration.current

    // Portrait 2 columns, Landscape 3 columns
    val columnCount = if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) 3 else 2

    Box(modifier = Modifier.fillMaxSize()) {
        when (val s = state) {
            is ShelfUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            is ShelfUiState.Error -> {
                Text(
                    text = s.message,
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.error
                )
            }

            is ShelfUiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(columnCount),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    items(
                        items = s.list,
                        key = { it.id },
                        // Premium takes full width
                        span = { brochure ->
                            GridItemSpan(if (brochure.type == BrochureType.BROCHURE_PREMIUM) columnCount else 1)
                        }
                    ) { brochure ->
                        BrochureCard(brochure)
                    }
                }
            }
        }
    }
}