package com.storiesplay.navigation

import SplashScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.storiesplay.screens.ForgotPasswordScreen
import com.storiesplay.screens.home.HomeScreen
import com.storiesplay.screens.Loginscreen.LoginScreen
import com.storiesplay.screens.SignUpScreen
import com.storiesplay.screens.home.DownloadScreen
import com.storiesplay.screens.home.NewsScreen
import com.storiesplay.screens.home.ProfileScreen
import com.storiesplay.screens.home.SearchScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = NavRoutes.Splash) {

        composable(NavRoutes.Splash) { SplashScreen(navController) }
        composable(NavRoutes.Login) { LoginScreen(navController) }
        composable(NavRoutes.SignUp) { SignUpScreen(navController) }
        composable(NavRoutes.ForgotPassword) { ForgotPasswordScreen(navController) }

        composable(NavRoutes.Home) { HomeScreen(navController) }
        composable(NavRoutes.Search) { SearchScreen(navController) }
        composable(NavRoutes.News) { NewsScreen(navController) }
        composable(NavRoutes.Downloads) { DownloadScreen(navController) }
        composable(NavRoutes.Profile) { ProfileScreen(navController) }
    }
}
