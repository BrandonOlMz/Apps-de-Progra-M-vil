package com.example.mitienda1.nav.NavGraph

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mitienda1.ui.login.LoginScreen
import com.example.mitienda1.ui.home.HomeScreen
import com.example.mitienda1.ui.productdetail.ProductDetailScreen
import com.example.mitienda1.ui.admin.AdminScreen

sealed class Routes(val route: String) {

    object Login : Routes("login")

    object Home : Routes("home")

    object ProductDetail : Routes("product_detail/{productId}/{allowComment}") {
        fun createRoute(productId: String, allowComment: Boolean): String {
            return "product_detail/$productId/$allowComment"
        }
    }

    object Admin : Routes("admin")
}

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    ) {

        // LOGIN
        composable(Routes.Login.route) {
            LoginScreen(navController)
        }

        // HOME (Lista de productos)
        composable(Routes.Home.route) {
            HomeScreen(navController)
        }

        // DETALLE DE PRODUCTO
        composable(
            route = Routes.ProductDetail.route
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(navController, productId)
        }

        // PANTALLA ADMIN
        composable(Routes.Admin.route) {
            AdminScreen(navController)
        }
    }
}