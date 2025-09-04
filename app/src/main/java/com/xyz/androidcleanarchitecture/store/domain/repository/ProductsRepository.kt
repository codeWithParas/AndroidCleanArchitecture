package com.xyz.androidcleanarchitecture.store.domain.repository

import arrow.core.Either
import com.xyz.androidcleanarchitecture.store.domain.model.NetworkError
import com.xyz.androidcleanarchitecture.store.domain.model.Product


/*
*
*
* Only Abstraction Code in Repository
*
* Why : For example for some reason if we have to change the dependent library (suppose switching from
*       retrofit to some other library), so we can do that easily.
*
* Either Library : return Either<Left(Error), Right(Success)>
* */

interface ProductsRepository {

    suspend fun getProducts() : Either<NetworkError, List<Product>>
}