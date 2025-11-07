package com.kk.cleanartechturesample.di


import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.kk.cleanartechturesample.data.api.UserApiService
import com.kk.cleanartechturesample.data.remote.UsersRemoteDataSource
import com.kk.cleanartechturesample.data.repository.UserRepositoryImpl
import com.kk.cleanartechturesample.domain.repository.UserRepository
import com.kk.cleanartechturesample.domain.usecase.GetUsersUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

private const val BASE_URL = "https://dummy-json.mock.beeceptor.com"


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule  {

    @Provides
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
                .addInterceptor(logger)
                .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(gson: Gson, client: OkHttpClient): Retrofit =
        Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()

    @Provides
    @Singleton
    fun provideUsersApi(retrofit: Retrofit): UserApiService =
        retrofit.create(UserApiService::class.java)

    @Provides
    @Singleton
    fun provideRemoteDataSource(api: UserApiService): UsersRemoteDataSource =
        UsersRemoteDataSource(api)

    @Provides
    @Singleton
    fun provideUserRepository(remote: UsersRemoteDataSource): UserRepository =
        UserRepositoryImpl(remote)

    @Provides
    @Singleton
    fun provideGetUsersUseCase(repository: UserRepository): GetUsersUseCase =
        GetUsersUseCase(repository)
}