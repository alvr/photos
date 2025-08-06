package com.example.photos.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class AlbumEntity(
    val id: Int,
    val title: String,
    val userId: Int
)
