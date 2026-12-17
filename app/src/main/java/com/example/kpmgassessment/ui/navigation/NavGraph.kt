package com.example.kpmgassessment.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kpmgassessment.di.AppContainer
import com.example.kpmgassessment.ui.accountdetail.AccountDetailScreen
import com.example.kpmgassessment.ui.home.HomeViewModel
import com.example.kpmgassessment.ui.login.LoginScreen
import com.example.kpmgassessment.ui.login.LoginViewModel
import com.example.kpmgassessment.ui.main.MainScreen
import com.example.kpmgassessment.ui.splash.SplashScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun NavGraph(
    container: AppContainer,
    navController: NavHostController = rememberNavController()
) {
    val isLoggedIn by container.sessionRepository.isLoggedIn.collectAsState()

    val loginViewModel: LoginViewModel = viewModel(
        factory = LoginViewModel.Factory(container.sessionRepository)
    )

    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.Factory(container.userRepository)
    )

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                isLoggedIn = isLoggedIn,
                onSplashFinished = { loggedIn ->
                    val destination = if (loggedIn) Screen.Main.route else Screen.Login.route
                    navController.navigate(destination) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Main.route) {
            MainScreen(
                homeViewModel = homeViewModel,
                onAccountSelected = { accountId ->
                    navController.navigate(Screen.AccountDetail.createRoute(accountId))
                },
                onLogoutClicked = {
                    CoroutineScope(Dispatchers.Main).launch {
                        container.sessionRepository.logout()
                        loginViewModel.resetState()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Main.route) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(
            route = Screen.AccountDetail.route,
            arguments = listOf(navArgument("accountId") { type = NavType.StringType })
        ) { backStackEntry ->
            val accountId = backStackEntry.arguments?.getString("accountId") ?: "acc_001"
            AccountDetailScreen(
                accountId = accountId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
