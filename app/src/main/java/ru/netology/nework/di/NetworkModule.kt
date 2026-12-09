package ru.netology.nework.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.netology.nework.data.remote.PostApi
import ru.netology.nework.data.local.AuthTokenStorage
import ru.netology.nework.data.remote.AuthApi
import ru.netology.nework.data.remote.EventApi
import ru.netology.nework.data.remote.UserApi
import ru.netology.nework.data.remote.JobApi

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://netomedia.ru/"

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
            redactHeader("Authorization")
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val originalRequest = chain.request()
                val token = AuthTokenStorage.getAccessToken()

                val request = if (token.isNullOrBlank()) {
                    originalRequest
                } else {
                    originalRequest.newBuilder()
                        .header(
                            "Authorization",
                            "Bearer $token",
                        )
                        .build()
                }

                chain.proceed(request)
            }
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(
                GsonConverterFactory.create(),
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideAuthApi(
        retrofit: Retrofit,
    ): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }

    @Provides
    @Singleton
    fun providePostApi(
        retrofit: Retrofit,
    ): PostApi {
        return retrofit.create(PostApi::class.java)
    }

    @Provides
    @Singleton
    fun provideEventApi(
        retrofit: Retrofit,
    ): EventApi {
        return retrofit.create(EventApi::class.java)
    }
    @Provides
    @Singleton
    fun provideUserApi(
        retrofit: Retrofit,
    ): UserApi {
        return retrofit.create(UserApi::class.java)
    }
    @Provides
    @Singleton
    fun provideJobApi(
        retrofit: Retrofit,
    ): JobApi {
        return retrofit.create(JobApi::class.java)
    }
}
