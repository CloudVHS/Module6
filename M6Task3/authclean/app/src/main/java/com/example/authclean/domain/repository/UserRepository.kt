package com.example.authclean.domain.repository

import com.example.authclean.data.remote.dto.UserDto

interface UserRepository {
    suspend fun getUsers(): Result<List<UserDto>>
    suspend fun getUsersById(id: Int): Result<UserDto>
}