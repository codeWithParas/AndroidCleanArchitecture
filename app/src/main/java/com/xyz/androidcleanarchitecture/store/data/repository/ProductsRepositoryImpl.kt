package com.xyz.androidcleanarchitecture.store.data.repository

import arrow.core.Either
import com.xyz.androidcleanarchitecture.store.data.mapper.toGeneralError
import com.xyz.androidcleanarchitecture.store.data.remote.ProductApi
import com.xyz.androidcleanarchitecture.store.domain.model.ApiError
import com.xyz.androidcleanarchitecture.store.domain.model.NetworkError
import com.xyz.androidcleanarchitecture.store.domain.model.Product
import com.xyz.androidcleanarchitecture.store.domain.repository.ProductsRepository
import javax.inject.Inject

class ProductsRepositoryImpl @Inject constructor(
    val productApi: ProductApi
) : ProductsRepository{

    override suspend fun getProducts(): Either<NetworkError, List<Product>> {

        return Either.catch {
            productApi.getProducts()
        }.mapLeft {
            it.toGeneralError()
        }
        //return Either.Right(listOf())
    }
}