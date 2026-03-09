package com.example.productapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.productapp.viewmodel.ProductViewModel

@Composable
fun ProductListScreen(
    navController: NavController,
    viewModel: ProductViewModel
) {

    if (viewModel.isLoading) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            CircularProgressIndicator()
        }

    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                "Products",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { navController.navigate("addProduct") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Product")
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {

                items(viewModel.products) { product ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                navController.navigate("productDetail/${product.id}")
                            },
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {

                        Row(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            AsyncImage(
                                model = product.image,
                                contentDescription = product.title,
                                modifier = Modifier.size(90.dp)
                            )

                            Spacer(modifier = Modifier.width(16.dp))

                            Column {

                                Text(
                                    product.title,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    "₹${product.price}",
                                    style = MaterialTheme.typography.bodyLarge
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    product.description,
                                    maxLines = 2,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}