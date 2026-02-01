package com.bonial.technicaltest.data.model

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class ShelfResponse(
    @SerializedName("_embedded") val embedded: EmbeddedDTO?
)

data class EmbeddedDTO(
    val contents: List<ShelfItemDTO>?
)

data class ShelfItemDTO(
    val contentType: String?,
    val content: JsonElement?
)

data class BrochureContentDTO(
    val id: Long?,
    val title: String?,
    val brochureImage: String?,
    val distance: Double?,
    val publisher: PublisherDTO?
)

data class PublisherDTO(
    val name: String?
)