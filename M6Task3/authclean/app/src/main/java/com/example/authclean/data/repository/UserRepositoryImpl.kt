package com.example.authclean.data.repository

import com.example.authclean.data.remote.api.UserApi
import com.example.authclean.data.remote.dto.UserDto
import com.example.authclean.domain.repository.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userApi: UserApi
) : UserRepository {
    override suspend fun getUsers(): Result<List<UserDto>> {
        return try {
            val users = userApi.getUsers()
            Result.success(users)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUsersById(id: Int): Result<UserDto> {
        return try {
            val user = userApi.getUser(id)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}