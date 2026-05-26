package com.success.domain.usecase

import com.success.domain.repository.UserRepository

class AddFavoriteUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(username: String, prizeId: String): Boolean {
        return repository.addFavorite(username, prizeId)
    }
}