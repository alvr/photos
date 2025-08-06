package com.example.photos.data.sources.remote

import com.example.photos.data.entities.PhotoEntity
import com.example.photos.data.sources.remote.api.PlaceholderApiClient
import javax.inject.Inject

internal class PhotosRemoteSourceImpl @Inject constructor(
    private val api: PlaceholderApiClient,
) : PhotosRemoteSource {
    override suspend fun getPhotos(): List<PhotoEntity> {
        return api.getPhotos()
    }
}
