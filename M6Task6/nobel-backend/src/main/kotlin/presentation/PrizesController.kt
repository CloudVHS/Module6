package com.success.presentation

import com.success.domain.usecase.GetLaureatesUseCase
import com.success.domain.usecase.GetPrizeByYearAndCategoryUseCase
import com.success.domain.usecase.GetPrizesUseCase
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.prizesRoutes(
    getPrizesUseCase: GetPrizesUseCase,
    getPrizeByYearAndCategoryUseCase: GetPrizeByYearAndCategoryUseCase,
    getLaureatesUseCase: GetLaureatesUseCase
) {
    authenticate("auth-jwt") {
        get("/prizes") {
            val prizes = getPrizesUseCase()
            call.respond(prizes)
        }

        get("/prizes/{year}/{category}") {
            val year = call.parameters["year"] ?: run {
                call.respond(HttpStatusCode.BadRequest, "Year required")
                return@get
            }
            val category = call.parameters["category"] ?: run {
                call.respond(HttpStatusCode.BadRequest, "Category required")
                return@get
            }

            val prize = getPrizeByYearAndCategoryUseCase(year, category)
            if (prize != null) {
                call.respond(prize)
            } else {
                call.respond(HttpStatusCode.NotFound, "Prize not found")
            }
        }

        get("/prizes/{year}/{category}/laureates") {
            val year = call.parameters["year"] ?: run {
                call.respond(HttpStatusCode.BadRequest, "Year required")
                return@get
            }
            val category = call.parameters["category"] ?: run {
                call.respond(HttpStatusCode.BadRequest, "Category required")
                return@get
            }

            val laureates = getLaureatesUseCase(year, category)
            call.respond(laureates)
        }
    }
}