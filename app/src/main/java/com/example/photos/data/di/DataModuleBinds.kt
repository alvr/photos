package com.example.photos.data.di

import com.example.photos.data.mappers.PhotoMapper
import com.example.photos.data.mappers.PhotoMapperImpl
import com.example.photos.data.repositories.PhotosRepositoryImpl
import com.example.photos.data.sources.remote.PhotosRemoteSource
import com.example.photos.data.sources.remote.PhotosRemoteSourceImpl
import com.example.photos.domain.repositories.PhotosRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataModuleBinds {

    @Binds
    abstract fun bindPhotosRemoteSource(source: PhotosRemoteSourceImpl): PhotosRemoteSource

    @Binds
    abstract fun bindPhotosRepository(repository: PhotosRepositoryImpl): PhotosRepository

    @Binds
    abstract fun bindPhotoMapper(mapper: PhotoMapperImpl): PhotoMapper
}