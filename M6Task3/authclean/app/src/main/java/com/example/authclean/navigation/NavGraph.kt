package com.example.authclean.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.authclean.presentation.auth.LoginScreen
import com.example.authclean.presentation.userlist.UsersListScreen
import com.example.authclean.presentation.userdetail.UserDetailScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object UsersList : Screen("users_list")
    object UserDetail : Screen("user_detail/{userId}") {
        fun passId(userId: Int): String = "user_detail/$userId"
    }
}

@Composable
fun NavGraph(
    onLoginSuccess: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    onLoginSuccess()
                    navController.navigate(Screen.UsersList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.UsersList.route) {
            UsersListScreen(
                onUserClick = { userId ->
                    navController.navigate(Screen.UserDetail.passId(userId))
                }
            )
        }

        composable(
            route = Screen.UserDetail.route,
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: 0
            UserDetailScreen(
                userId = userId,
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.UsersList.route) { inclusive = true }
                    }
                }
            )
        }
    }
}