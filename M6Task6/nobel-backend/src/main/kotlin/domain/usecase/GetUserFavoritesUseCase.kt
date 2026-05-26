package com.success.domain.usecase

import com.success.domain.model.NobelPrize
import com.success.domain.repository.UserRepository

class GetUserFavoritesUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(username: String): List<NobelPrize> {
        return repository.getUserFavorites(username)
    }
}