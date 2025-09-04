package com.xyz.androidcleanarchitecture.store.presentation.products_screen

import com.xyz.androidcleanarchitecture.store.domain.model.Product

data class ProductsViewStates(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)
