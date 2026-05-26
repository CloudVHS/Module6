package com.success.domain.repository

import com.success.domain.model.Laureate
import com.success.domain.model.NobelPrize

interface NobelRepository {
    suspend fun getAllPrizes(): List<NobelPrize>
    suspend fun getPrizeByYearAndCategory(year: String, category: String): NobelPrize?
    suspend fun getLaureatesByYearAndCategory(year: String, category: String): List<Laureate>
}