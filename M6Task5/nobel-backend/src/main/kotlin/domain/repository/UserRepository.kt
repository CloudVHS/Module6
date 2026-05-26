package com.success.domain.repository

import com.success.domain.model.NobelPrize
import com.success.domain.model.User

interface UserRepository {
    suspend fun findByUsername(username: String): User?
    suspend fun getUserFavorites(username: String): List<NobelPrize>
    suspend fun addFavorite(username: String, prizeId: String): Boolean
    suspend fun removeFavorite(username: String, prizeId: String)
}