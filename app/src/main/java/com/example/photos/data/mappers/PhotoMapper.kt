package com.example.photos.data.mappers

import com.example.photos.data.entities.PhotoEntity
import com.example.photos.domain.model.PhotoModel

interface PhotoMapper {

    fun toModel(photo: PhotoEntity): PhotoModel
}