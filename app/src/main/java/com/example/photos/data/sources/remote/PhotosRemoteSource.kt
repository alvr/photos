package com.example.photos.data.sources.remote

import com.example.photos.data.entities.PhotoEntity

interface PhotosRemoteSource {
    suspend fun getPhotos(): List<PhotoEntity>
}
