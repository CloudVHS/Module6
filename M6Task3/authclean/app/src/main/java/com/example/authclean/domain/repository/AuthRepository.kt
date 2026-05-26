package com.example.authclean.domain.repository

import com.example.authclean.data.remote.dto.LoginResponse

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<LoginResponse>
    suspend fun logout()
}