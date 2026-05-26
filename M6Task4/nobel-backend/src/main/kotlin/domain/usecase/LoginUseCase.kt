package com.success.domain.usecase

import com.success.domain.model.User
import com.success.domain.repository.UserRepository
import com.success.security.PasswordHasher

class LoginUseCase(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(username: String, password: String): User? {
        val user = userRepository.findByUsername(username)
        return if (user != null && PasswordHasher.verify(password, user.passwordHash)) {
            user
        } else null
    }
}