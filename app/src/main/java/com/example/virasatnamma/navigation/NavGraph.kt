package com.example.virasatnamma.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.virasatnamma.screens.DetailScreen
import com.example.virasatnamma.screens.HomeScreen
import com.example.virasatnamma.screens.PassportScreen
import com.example.virasatnamma.screens.QrScannerScreen
import com.example.virasatnamma.screens.SettingsScreen
import com.example.virasatnamma.screens.SplashScreen
import com.example.virasatnamma.viewmodel.HeritageViewModel

object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val DETAIL = "detail/{siteId}"
    const val SCANNER = "scanner"
    const val PASSPORT = "passport"
    const val SETTINGS = "settings"

    fun detailRoute(siteId: String) = "detail/$siteId"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    val viewModel: HeritageViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(onNavigateToHome = {
                navController.navigate(Routes.HOME) {
                    popUpTo(Routes.SPLASH) { inclusive = true }
                }
            })
        }

        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onSiteClick = { siteId ->
                    navController.navigate(Routes.detailRoute(siteId))
                },
                onScannerClick = {
                    navController.navigate(Routes.SCANNER)
                },
                onPassportClick = {
                    navController.navigate(Routes.PASSPORT)
                },
                onSettingsClick = {
                    navController.navigate(Routes.SETTINGS)
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("siteId") { type = NavType.StringType })
        ) { backStackEntry ->
            val siteId = backStackEntry.arguments?.getString("siteId") ?: ""
            DetailScreen(
                siteId = siteId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.SCANNER) {
            QrScannerScreen(
                viewModel = viewModel,
                onSiteScanned = { siteId ->
                    navController.navigate(Routes.detailRoute(siteId)) {
                        popUpTo(Routes.SCANNER) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PASSPORT) {
            PassportScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
