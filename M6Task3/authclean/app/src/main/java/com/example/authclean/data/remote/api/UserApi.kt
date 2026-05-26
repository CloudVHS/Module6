package com.example.authclean.data.remote.api

import com.example.authclean.data.remote.dto.UserDto
import com.example.authclean.data.remote.dto.UserResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.url
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserApi @Inject constructor(
    private val client: HttpClient
) {
//    private val baseUrl = "https://dummyjson.com"

    private val baseUrl = "http://192.168.31.116:8080"

//    suspend fun getUsers(): List<UserDto> {
//        val response: UserResponse = client.get {
//            url("$baseUrl/api/users")
//        }.body()
//        return response.users
//    }

    suspend fun getUsers(): List<UserDto> {
        return client.get {
            url("$baseUrl/api/users")
        }.body()
    }

    suspend fun getUser(id: Int): UserDto {
        return client.get {
            url("$baseUrl/api/user/profile")
        }.body()
    }
}