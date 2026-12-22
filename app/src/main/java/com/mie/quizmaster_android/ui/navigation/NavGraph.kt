package com.mie.quizmaster_android.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mie.quizmaster_android.data.repository.UserRepositoryImpl
import com.mie.quizmaster_android.ui.auth.AuthViewModel
import com.mie.quizmaster_android.ui.auth.LoginScreen
import com.mie.quizmaster_android.ui.home.HomeScreen

object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
}

@Composable
fun QuizMasterNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val authViewModel = AuthViewModel(UserRepositoryImpl())

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = authViewModel,
                onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.HOME) {
            HomeScreen()
        }
    }
}
