package com.success.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class NobelPrize(
    val awardYear: String,
    val category: String,
    val categoryFullName: String,
    val laureates: List<Laureate>
)
