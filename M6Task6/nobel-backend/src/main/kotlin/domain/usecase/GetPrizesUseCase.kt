package com.success.domain.usecase

import com.success.domain.model.NobelPrize
import com.success.domain.repository.NobelRepository

class GetPrizesUseCase (
    private val repository: NobelRepository
) {
    suspend operator fun invoke(): List<NobelPrize> {
        return repository.getAllPrizes()
    }
}