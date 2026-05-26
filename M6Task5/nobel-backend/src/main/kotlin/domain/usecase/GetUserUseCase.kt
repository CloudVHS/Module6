package com.success.domain.usecase

import com.success.domain.model.User
import com.success.domain.repository.UserRepository

class GetUserUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(username: String): User? {
        return repository.findByUsername(username)
    }
}