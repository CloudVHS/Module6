package com.example.authclean.data.repository

import com.example.authclean.data.local.TokenManager
import com.example.authclean.data.remote.api.AuthApi
import com.example.authclean.data.remote.dto.LoginRequest
import com.example.authclean.data.remote.dto.LoginResponse
import com.example.authclean.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenManager: TokenManager
) : AuthRepository {
    override suspend fun login(
        username: String,
        password: String
    ): Result<LoginResponse> {
        return try {
            val response = authApi.login(LoginRequest(username, password))
            tokenManager.saveToken(response.token)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() {
        tokenManager.clearToken()
    }

}