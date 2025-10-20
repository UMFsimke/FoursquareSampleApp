package com.interview.android.di

import android.content.Context
import com.interview.android.data.database.AppDatabase
import com.interview.android.data.repository.auth.AuthRepository
import com.interview.android.data.repository.auth.AuthRepositoryImpl
import com.interview.android.data.repository.place.PlacesRepository
import com.interview.android.data.repository.place.PlacesRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext applicationContext: Context
    ) = AppDatabase.initDatabase(applicationContext)

    @Provides
    @Singleton
    fun providePlacesDao(database: AppDatabase) = database.placeDao()

    @Provides
    @Singleton
    fun provideAuthRepository(
        repository: AuthRepositoryImpl
    ): AuthRepository = repository

    @Provides
    @Singleton
    fun providePlacesRepository(
        repository: PlacesRepositoryImpl
    ): PlacesRepository = repository
}