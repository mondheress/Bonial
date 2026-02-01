package com.bonial.technicaltest.domain

import com.bonial.technicaltest.domain.model.Brochure
import com.bonial.technicaltest.domain.model.BrochureType
import com.bonial.technicaltest.domain.repository.BrochureRepository
import com.bonial.technicaltest.domain.usecase.GetFilteredBrochuresUseCase
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Test

class GetFilteredBrochuresUseCaseTest {

    private val repository: BrochureRepository = mockk()

    @Test
    fun `returns only brochures closer than 5km`() = runTest {
        val useCase = GetFilteredBrochuresUseCase(repository)

        coEvery { repository.fetchBrochures() } returns listOf(
            Brochure("1", "Near", "Shop", null, 2.0, BrochureType.BROCHURE),
            Brochure("2", "Far", "Shop", null, 7.0, BrochureType.BROCHURE)
        )

        val result = useCase()

        assertEquals(1, result.size)
        assertTrue(result.first().distance < 5.0)
    }
}
