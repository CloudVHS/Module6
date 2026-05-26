package com.example.authclean.data.remote.api

import com.example.authclean.data.remote.dto.LoginRequest
import com.example.authclean.data.remote.dto.LoginResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthApi @Inject constructor(
    private val client: HttpClient
) {
    private val baseUrl = "http://192.168.31.116:8080"

//    private val baseUrl = "https://dummyjson.com"
//    private val baseUrl = "https://reqres.in"


    suspend fun login(request: LoginRequest): LoginResponse {
        return client.post {
            url("$baseUrl/api/auth/login")
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }
}