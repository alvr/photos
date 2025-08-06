package com.example.photos.data.repositories

import com.example.photos.data.mappers.PhotoMapper
import com.example.photos.data.sources.remote.PhotosRemoteSource
import com.example.photos.domain.model.PhotoModel
import com.example.photos.domain.repositories.PhotosRepository
import javax.inject.Inject

internal class PhotosRepositoryImpl @Inject constructor(
    private val remoteSource: PhotosRemoteSource,
    private val mapper: PhotoMapper,
) : PhotosRepository {
    override suspend fun getPhotos(): List<PhotoModel> =
        remoteSource.getPhotos().map(mapper::toModel)
}
