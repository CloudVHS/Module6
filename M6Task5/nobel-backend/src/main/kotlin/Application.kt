package com.success

import com.success.data.database.DataImporter
import com.success.data.database.DatabaseFactory
import com.success.di.AppModule
import com.success.plugins.configureAuthentication
import com.success.plugins.configureCORS
import com.success.plugins.configureCallLogging
import com.success.plugins.configureOpenAPI
import com.success.plugins.configureSerialization
import com.success.presentation.authRoutes
import com.success.presentation.configureRouting
import com.success.presentation.favoritesRoutes
import com.success.presentation.prizesRoutes
import io.ktor.server.application.*
import io.ktor.server.routing.routing
import kotlinx.coroutines.runBlocking

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    DatabaseFactory.init()

//    runBlocking {
//        DataImporter().importPrizes()
//    }

    configureRouting()
    configureAuthentication()
    configureCORS()
    configureCallLogging()
    configureSerialization()
    configureOpenAPI()

    routing {
        authRoutes(AppModule.loginUseCase)
        prizesRoutes(
            AppModule.getPrizesUseCase,
            AppModule.getPrizeByYearAndCategoryUseCase,
            AppModule.getLaureatesUseCase
        )

        favoritesRoutes(
            AppModule.getUserUseCase,
            AppModule.getUserFavoritesUseCase,
            AppModule.addFavoriteUseCase,
            AppModule.removeFavoriteUseCase
        )
    }
}
