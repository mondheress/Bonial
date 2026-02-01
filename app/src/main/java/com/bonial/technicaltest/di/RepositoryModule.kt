package com.bonial.technicaltest.di

import com.bonial.technicaltest.data.api.BonialApi
import com.bonial.technicaltest.data.repository.BrochureRepositoryImpl
import com.bonial.technicaltest.domain.repository.BrochureRepository
import com.bonial.technicaltest.domain.usecase.GetFilteredBrochuresUseCase
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideRepository(
        api: BonialApi,
        gson: Gson
    ): BrochureRepository {
        return BrochureRepositoryImpl(api, gson)
    }

    @Provides
    fun provideUseCase(repository: BrochureRepository): GetFilteredBrochuresUseCase {
        return GetFilteredBrochuresUseCase(repository)
    }
}