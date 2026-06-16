package com.example.stockpro.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.stockpro.ui.screens.*
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val viewModel: StockViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {

        // Pantalla 1
        composable("login") {
            LoginScreen(navController = navController)
        }

        // Pantalla 2: recibe el nombre como argumento en la ruta
        composable(
            route = "catalogo/{nombreOperario}",
            arguments = listOf(navArgument("nombreOperario") { type = NavType.StringType })
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombreOperario") ?: ""
            CatalogoScreen(
                navController    = navController,
                viewModel        = viewModel,
                nombreOperario   = nombre
            )
        }

        // Pantalla 3: recibe el id del producto
        composable(
            route = "edicion/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("productoId") ?: 0
            EdicionStockScreen(
                navController = navController,
                viewModel     = viewModel,
                productoId    = id
            )
        }

        // Pantalla 4
        composable("reporte") {
            ReporteScreen(
                navController = navController,
                viewModel     = viewModel
            )
        }
    }
}