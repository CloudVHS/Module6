package com.success.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NobelPrizesResponse(
    @SerialName("nobelPrizes")
    val nobelPrizes: List<NobelPrizeRemote> = emptyList()
)

@Serializable
data class NobelPrizeRemote(
    @SerialName("id")
    val id: String = "",
    @SerialName("awardYear")
    val awardYear: String = "",
    @SerialName("category")
    val category: CategoryName? = null,
    @SerialName("categoryFullName")
    val fullName: CategoryName? = null,
    @SerialName("motivation")
    val motivation: String? = null,
    @SerialName("laureates")
    val laureates: List<LaureateRemote>? = emptyList()
)

@Serializable
data class LaureateRemote(
    @SerialName("id")
    val id: String = "",
    @SerialName("fullName")
    val fullName: FullName? = null,
    @SerialName("portion")
    val portion: String = "",
    @SerialName("motivation")
    val motivation: Motivation? = null,
    @SerialName("portraitUrl")
    val portraitUrl: String? = null
)

@Serializable
data class CategoryName(
    @SerialName("en")
    val en: String = ""
)

@Serializable
data class FullName(
    @SerialName("en")
    val en: String = ""
)

@Serializable
data class Motivation(
    @SerialName("en")
    val en: String = ""
)