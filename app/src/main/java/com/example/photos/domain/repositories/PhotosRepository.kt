package com.example.photos.domain.repositories

import com.example.photos.domain.model.PhotoModel

interface PhotosRepository {
    suspend fun getPhotos(): List<PhotoModel>
}
