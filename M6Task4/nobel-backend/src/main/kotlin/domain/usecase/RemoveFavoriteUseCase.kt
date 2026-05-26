package com.success.domain.usecase

import com.success.domain.repository.UserRepository

class RemoveFavoriteUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(username: String, prizeId: String) {
        repository.removeFavorite(username, prizeId)
    }
}