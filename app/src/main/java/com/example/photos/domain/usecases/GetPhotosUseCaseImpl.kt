package com.example.photos.domain.usecases

import com.example.photos.domain.repositories.PhotosRepository
import javax.inject.Inject

class GetPhotosUseCaseImpl @Inject constructor(
    private val repository: PhotosRepository,
) : GetPhotosUseCase {
    override suspend operator fun invoke() = repository.getPhotos()
}
