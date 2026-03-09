package com.example.productapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.productapp.ui.screens.*
import com.example.productapp.ui.screens.ProductListScreen
import com.example.productapp.viewmodel.ProductViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val viewModel: ProductViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "productList"
    ) {

        composable("productList") {
            ProductListScreen(navController, viewModel)
        }

        composable("addProduct") {
            AddProductScreen(navController, viewModel)
        }

        composable("productDetail/{productId}") { backStackEntry ->

            val productId =
                backStackEntry.arguments?.getString("productId")?.toIntOrNull()

            val product = productId?.let { viewModel.getProductById(it) }

            if (product != null) {
                ProductDetailScreen(product)
            }
        }
    }
}