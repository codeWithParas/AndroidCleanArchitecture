package com.xyz.androidcleanarchitecture.di

import com.xyz.androidcleanarchitecture.store.data.repository.ProductsRepositoryImpl
import com.xyz.androidcleanarchitecture.store.domain.repository.ProductsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProductsRepository(
        myRepositoryImpl: ProductsRepositoryImpl
    ): ProductsRepository

}