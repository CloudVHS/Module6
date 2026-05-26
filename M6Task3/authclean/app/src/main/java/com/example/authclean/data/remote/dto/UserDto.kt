package com.example.authclean.data.remote.dto

import kotlinx.serialization.Serializable

//@Serializable
//data class UserDto(
//    val id: Int,
//    val firstName: String,
//    val lastName: String,
//    val email: String,
//    val image: String,
//    val username: String
//)

@Serializable
data class UserDto(
    val id: Int,
    val username: String,
    val email: String,
    val avatarUrl: String? = null,
    val languagePref: String? = null,
    val currentHskLevel: Int = 1
)

@Serializable
data class UserResponse(
    val users: List<UserDto>
)