package com.success.presentation

import com.success.domain.usecase.*
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Int,
    val username: String,
    val role: String
)

@Serializable
data class MessageResponse(
    val message: String
)

fun Route.favoritesRoutes(
    getUserUseCase: GetUserUseCase,
    getUserFavoritesUseCase: GetUserFavoritesUseCase,
    addFavoriteUseCase: AddFavoriteUseCase,
    removeFavoriteUseCase: RemoveFavoriteUseCase
) {
    authenticate("auth-jwt") {
        get("/users/me") {
            val principal = call.principal<JWTPrincipal>()
            val username = principal?.payload?.getClaim("username")?.asString()

            if (username == null) {
                call.respond(HttpStatusCode.Unauthorized)
                return@get
            }

            val user = getUserUseCase(username)
            if (user != null) {
                call.respond(UserResponse(user.id, user.username, user.role))
            } else {
                call.respond(HttpStatusCode.NotFound, "User not found")
            }
        }

        get("/users/me/prizes") {
            val principal = call.principal<JWTPrincipal>()
            val username = principal?.payload?.getClaim("username")?.asString()

            if (username == null) {
                call.respond(HttpStatusCode.Unauthorized)
                return@get
            }

            val favorites = getUserFavoritesUseCase(username)
            call.respond(favorites)
        }

        post("/users/me/prizes/{prizeId}") {
            val principal = call.principal<JWTPrincipal>()
            val username = principal?.payload?.getClaim("username")?.asString()
            val prizeId = call.parameters["prizeId"]

            if (username == null || prizeId == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            val success = addFavoriteUseCase(username, prizeId)
            if (success) {
                call.respond(MessageResponse("Added to favorites"))
            } else {
                call.respond(HttpStatusCode.NotFound, "Prize not found")
            }
        }

        delete("/users/me/prizes/{prizeId}") {
            val principal = call.principal<JWTPrincipal>()
            val username = principal?.payload?.getClaim("username")?.asString()
            val prizeId = call.parameters["prizeId"]

            if (username == null || prizeId == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@delete
            }

            removeFavoriteUseCase(username, prizeId)
            call.respond(MessageResponse("Removed from favorites"))
        }
    }
}