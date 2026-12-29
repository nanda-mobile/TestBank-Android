package com.test.coforgeTest.di

import com.test.coforgeTest.data.AuthRepositoryImpl
import com.test.coforgeTest.data.MockAccountRepository
import com.test.coforgeTest.data.UserApiService
import com.test.coforgeTest.data.UserRepositoryImpl
import com.test.coforgeTest.domain.AccountRepository
import com.test.coforgeTest.domain.AuthRepository
import com.test.coforgeTest.domain.UserRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides @Singleton
    fun api(): UserApiService = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(UserApiService::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds abstract fun auth(impl: AuthRepositoryImpl): AuthRepository
    @Binds abstract fun user(impl: UserRepositoryImpl): UserRepository
    @Binds abstract fun account(impl: MockAccountRepository): AccountRepository
}