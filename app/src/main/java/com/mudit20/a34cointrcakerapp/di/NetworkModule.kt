package com.mudit20.a34cointrcakerapp.di

import com.mudit20.a34cointrcakerapp.data.respository.CoinRepositoryimp
import com.mudit20.a34cointrcakerapp.domain.model.repository.CoinRepository
import com.mudit20.a34cointrcakerapp.domain.usecase.CoinUseCase
import com.mudit20.a34cointrcakerapp.remote.api.CoinApi
import com.mudit20.a34cointrcakerapp.remote.utils.coinremoteutil.Base_Url
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideAuthInterceptor(): Interceptor {
        return Interceptor { chain ->
            val newRequest = chain.request().newBuilder()
                // IMPORTANT: Replace with your actual API key from Step 2
                .addHeader("Authorization", "Bearer 4d4969d27ce52c6c5c4852f6242ce525f07a19cc5778c7f289bed197683336b0")
                .build()
            chain.proceed(newRequest)
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        authInterceptor: Interceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .addConverterFactory(MoshiConverterFactory.create())
            .client(okHttpClient)
            .baseUrl(Base_Url)
            .build()
    }

    @Provides
    @Singleton
    fun provideCoinApi(retrofit: Retrofit): CoinApi {
        return retrofit.create(CoinApi::class.java)
    }

    @Singleton
    @Provides
    fun provideCoinRepository(api: CoinApi): CoinRepository {
        return CoinRepositoryimp(api)
    }

    @Singleton
    @Provides
    fun provideCoinUseCase(repository: CoinRepository): CoinUseCase {
        return CoinUseCase(repository)
    }
}

//this are connetdt to each other niche se upr connected hai
//this will use in api