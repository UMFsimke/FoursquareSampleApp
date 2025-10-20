package com.interview.android.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.interview.android.BuildConfig
import com.interview.android.data.network.api.PlacesApi
import com.interview.android.data.network.data_source.NetworkDataSource
import com.interview.android.data.network.data_source.NetworkDataSourceImpl
import com.interview.android.data.network.interceptors.ApiVersionHeaderInterceptor
import com.interview.android.data.network.interceptors.AuthInterceptor
import com.interview.android.data.network.interceptors.ErrorInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = BuildConfig.BASE_URL

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides
    @Singleton
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        apiVersionHeaderInterceptor: ApiVersionHeaderInterceptor,
        authInterceptor: AuthInterceptor,
        errorInterceptor: ErrorInterceptor,
        loggingInterceptor: HttpLoggingInterceptor,
    ): OkHttpClient {
        var client = OkHttpClient.Builder()
            .addInterceptor(apiVersionHeaderInterceptor)
            .addInterceptor(authInterceptor)
            .addInterceptor(errorInterceptor)

        if (BuildConfig.DEBUG) {
            client = client.addInterceptor(loggingInterceptor)
        }

        return client.build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient, gson: Gson): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    @Provides
    @Singleton
    fun providePlacesApi(retrofit: Retrofit): PlacesApi {
        return retrofit.create(PlacesApi::class.java)
    }

    @Provides
    @Singleton
    fun provideNetworkDataSource(networkDataSourceImpl: NetworkDataSourceImpl): NetworkDataSource {
        return networkDataSourceImpl
    }
}