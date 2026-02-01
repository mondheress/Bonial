package com.bonial.technicaltest.presentation.ui.main

import com.bonial.technicaltest.domain.model.Brochure
import com.bonial.technicaltest.domain.model.BrochureType
import com.bonial.technicaltest.domain.usecase.GetFilteredBrochuresUseCase
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ShelfViewModelTest {

    private val useCase: GetFilteredBrochuresUseCase = mockk()

    @Test
    fun `loadBrochures updates state to Success`() = runTest {

        val dispatcher = StandardTestDispatcher(testScheduler)
        Dispatchers.setMain(dispatcher)

        coEvery { useCase() } returns listOf(
            Brochure("1", "Title", "Retailer", null, 1.0, BrochureType.BROCHURE)
        )

        val viewModel = ShelfViewModel(useCase)

        viewModel.loadBrochures()

        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is ShelfUiState.Success)

        Dispatchers.resetMain()
    }
}
