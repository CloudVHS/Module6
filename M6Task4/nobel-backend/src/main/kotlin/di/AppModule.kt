package com.success.di

import com.success.data.repository.PostgresNobelRepository
import com.success.data.repository.UserRepositoryImpl
import com.success.domain.repository.NobelRepository
import com.success.domain.repository.UserRepository
import com.success.domain.usecase.AddFavoriteUseCase
import com.success.domain.usecase.GetLaureatesUseCase
import com.success.domain.usecase.GetPrizeByYearAndCategoryUseCase
import com.success.domain.usecase.GetPrizesUseCase
import com.success.domain.usecase.GetUserFavoritesUseCase
import com.success.domain.usecase.GetUserUseCase
import com.success.domain.usecase.LoginUseCase
import com.success.domain.usecase.RemoveFavoriteUseCase
import kotlin.getValue

object AppModule {
    val nobelRepository: NobelRepository by lazy {
//        InMemoryNobelRepository()
        PostgresNobelRepository()
    }

    val userRepository: UserRepository by lazy {
        UserRepositoryImpl()
    }

    val loginUseCase by lazy { LoginUseCase(userRepository) }
    val getUserUseCase by lazy { GetUserUseCase(userRepository) }
    val getUserFavoritesUseCase by lazy { GetUserFavoritesUseCase(userRepository) }
    val addFavoriteUseCase by lazy { AddFavoriteUseCase(userRepository) }
    val removeFavoriteUseCase by lazy { RemoveFavoriteUseCase(userRepository) }

    val getPrizesUseCase by lazy { GetPrizesUseCase(nobelRepository) }
    val getPrizeByYearAndCategoryUseCase by lazy { GetPrizeByYearAndCategoryUseCase(nobelRepository) }
    val getLaureatesUseCase by lazy { GetLaureatesUseCase(nobelRepository) }
}