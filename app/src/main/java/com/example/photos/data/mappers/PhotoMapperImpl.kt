package com.example.photos.data.mappers

import com.example.photos.data.entities.PhotoEntity
import com.example.photos.domain.model.PhotoModel
import javax.inject.Inject

internal class PhotoMapperImpl @Inject constructor() : PhotoMapper {
    override fun toModel(photo: PhotoEntity): PhotoModel = PhotoModel(
        id = photo.id,
        title = photo.title,
        thumbnailUrl = photo.thumbnailUrl,
        albumId = photo.albumId,
        likes = 0,
    )
}