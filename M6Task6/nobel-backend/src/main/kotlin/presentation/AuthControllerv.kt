package com.success.presentation

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.success.domain.model.LoginRequest
import com.success.domain.usecase.LoginUseCase
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.Date

fun Route.authRoutes(loginUseCase: LoginUseCase) {
    post("/auth/login") {
        val request = call.receive<LoginRequest>()
        val user = loginUseCase(request.username, request.password)

        if (user != null) {
            val token = generateToken(user.username, user.role)
            call.respond(mapOf("token" to token))
        } else {
            call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid credentials"))
        }
    }
}

private fun generateToken(username: String, role: String): String {
    val jwtSecret = "my-super-secret-key-that-is-at-least-32-characters-long"
    val jwtIssuer = "ktor-server"
    val jwtAudience = "ktor-client"

    return JWT.create()
        .withIssuer(jwtIssuer)
        .withAudience(jwtAudience)
        .withClaim("username", username)
        .withClaim("role", role)
        .withExpiresAt(Date(System.currentTimeMillis() + 30 * 60 * 1000))
        .sign(Algorithm.HMAC256(jwtSecret))
}