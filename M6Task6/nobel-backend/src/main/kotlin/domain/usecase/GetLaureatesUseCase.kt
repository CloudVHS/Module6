package com.success.domain.usecase

import com.success.domain.model.Laureate
import com.success.domain.repository.NobelRepository

class GetLaureatesUseCase (
    private val repository: NobelRepository
) {
    suspend operator fun invoke(year: String, category: String): List<Laureate> {
        return repository.getLaureatesByYearAndCategory(year, category)
    }
}