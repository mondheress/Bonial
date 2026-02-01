package com.bonial.technicaltest.domain.usecase

import com.bonial.technicaltest.domain.model.Brochure
import com.bonial.technicaltest.domain.repository.BrochureRepository

class GetFilteredBrochuresUseCase(
    private val repository: BrochureRepository
) {
    suspend operator fun invoke(
        maxDistanceKm: Double = 5.0
    ): List<Brochure> {
        return repository.fetchBrochures()
            .asSequence()
            .filter { it.distance < maxDistanceKm }
            .toList()
    }
}



