package com.bonial.technicaltest.domain.repository

import com.bonial.technicaltest.domain.model.Brochure

interface BrochureRepository {
    suspend fun fetchBrochures(): List<Brochure>
}