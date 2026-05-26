package com.example.authclean.domain.usecase

import com.example.authclean.data.remote.dto.UserDto
import com.example.authclean.domain.repository.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(userId: Int): Result<UserDto> {
        return userRepository.getUsersById(userId)
    }
}