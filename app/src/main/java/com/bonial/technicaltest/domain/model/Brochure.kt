package com.bonial.technicaltest.domain.model

data class Brochure(
    val id: String,
    val title: String,
    val retailerName: String,
    val imageUrl: String?,
    val distance: Double,
    val type: BrochureType
)