package com.bonial.technicaltest.data.repository

import com.bonial.technicaltest.data.api.BonialApi
import com.bonial.technicaltest.data.model.BrochureContentDTO
import com.bonial.technicaltest.data.model.ShelfItemDTO
import com.bonial.technicaltest.domain.model.Brochure
import com.bonial.technicaltest.domain.model.BrochureType
import com.bonial.technicaltest.domain.error.DataError
import com.bonial.technicaltest.domain.repository.BrochureRepository
import com.google.gson.Gson
import jakarta.inject.Inject

class BrochureRepositoryImpl @Inject constructor(
    private val api: BonialApi,
    private val gson: Gson
) : BrochureRepository {

    override suspend fun fetchBrochures(): List<Brochure> {
        val response = api.getShelf()

        if (!response.isSuccessful) {
            throw DataError.Network(response.code())
        }

        val body = response.body() ?: throw DataError.Parsing

        return body.embedded?.contents
            .orEmpty()
            .mapNotNull { item ->
                item.content
                    ?.takeIf { it.isJsonObject }
                    ?.let {
                        runCatching {
                            val dto = gson.fromJson(it, BrochureContentDTO::class.java)
                            item.toDomain(dto)
                        }.getOrNull()
                    }
            }
    }


    private fun ShelfItemDTO.toDomain(content: BrochureContentDTO): Brochure? {
        val type = when (contentType) {
            "brochurePremium" -> BrochureType.BROCHURE_PREMIUM
            "brochure" -> BrochureType.BROCHURE
            else -> return null
        }

        return Brochure(
            id = content.id?.toString().orEmpty(),
            title = content.title.orEmpty(),
            retailerName = content.publisher?.name ?: "Unknown",
            imageUrl = content.brochureImage,
            distance = content.distance ?: 0.0,
            type = type
        )
    }
}
