package com.bonial.technicaltest.repository

import com.bonial.technicaltest.data.api.BonialApi
import com.bonial.technicaltest.data.model.EmbeddedDTO
import com.bonial.technicaltest.data.model.ShelfItemDTO
import com.bonial.technicaltest.data.model.ShelfResponse
import com.bonial.technicaltest.data.repository.BrochureRepositoryImpl
import com.bonial.technicaltest.domain.model.BrochureType
import com.google.gson.Gson
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Test
import retrofit2.Response

class BrochureRepositoryImplTest {

    private val api: BonialApi = mockk()
    private val gson = Gson()

    @Test
    fun `fetchBrochures returns only valid brochure items`() = runTest {
        val repository = BrochureRepositoryImpl(api, gson)

        val invalidJson = gson.toJsonTree(listOf("a", "b"))
        val validJson = gson.toJsonTree(
            mapOf(
                "id" to 1,
                "title" to "Test",
                "distance" to 1.0,
                "publisher" to mapOf("name" to "Lidl")
            )
        )

        val response = ShelfResponse(
            embedded = EmbeddedDTO(
                contents = listOf(
                    ShelfItemDTO("superBannerCarousel", invalidJson),
                    ShelfItemDTO("brochure", validJson)
                )
            )
        )

        coEvery { api.getShelf() } returns Response.success(response)

        val result = repository.fetchBrochures()

        assertEquals(1, result.size)
        assertEquals(BrochureType.BROCHURE, result.first().type)
    }
}
