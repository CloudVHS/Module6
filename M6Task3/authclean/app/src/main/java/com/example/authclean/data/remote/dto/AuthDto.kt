package com.example.authclean.data.remote.dto

import kotlinx.serialization.Serializable

//@Serializable
//data class LoginRequest(
//    val username: String,
//    val password: String
//)
//
//@Serializable
//data class LoginResponse(
//    val id: Int,
//    val username: String,
//    val email: String,
//    val firstName: String,
//    val lastName: String,
//    val token: String
//)

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val userId: Int,
    val username: String,
    val email: String,
    val token: String
)