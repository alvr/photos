package com.example.photos.domain.usecases

import com.example.photos.domain.model.PhotoModel

interface GetPhotosUseCase {
    suspend operator fun invoke(): List<PhotoModel>
}
