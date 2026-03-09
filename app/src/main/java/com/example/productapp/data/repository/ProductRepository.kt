package com.example.productapp.data.repository

import com.example.productapp.data.api.RetrofitInstance

class ProductRepository {

    suspend fun getProducts() =
        RetrofitInstance.api.getProducts()
}