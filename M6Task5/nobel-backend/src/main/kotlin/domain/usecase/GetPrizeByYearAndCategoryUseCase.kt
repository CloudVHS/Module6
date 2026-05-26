package com.success.domain.usecase

import com.success.domain.model.NobelPrize
import com.success.domain.repository.NobelRepository

class GetPrizeByYearAndCategoryUseCase (
    private val repository: NobelRepository
)  {
    suspend operator fun invoke(year: String, category: String): NobelPrize? {
        return repository.getPrizeByYearAndCategory(year, category)
    }
}