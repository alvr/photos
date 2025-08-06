package com.example.photos.domain.di

import com.example.photos.domain.usecases.GetPhotosUseCase
import com.example.photos.domain.usecases.GetPhotosUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCasesModule {

    @Binds
    internal abstract fun bindGetPhotosUseCase(useCase: GetPhotosUseCaseImpl): GetPhotosUseCase
}