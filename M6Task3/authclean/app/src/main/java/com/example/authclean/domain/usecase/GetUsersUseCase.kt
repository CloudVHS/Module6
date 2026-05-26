package com.example.authclean.domain.usecase

import com.example.authclean.data.remote.dto.UserDto
import com.example.authclean.domain.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): Result<List<UserDto>> {
        return userRepository.getUsers()
    }
}