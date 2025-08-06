package com.example.photos.domain.model

data class PhotoModel(
    val albumId: Int,
    val id: Int,
    val thumbnailUrl: String,
    val title: String,
    val likes: Int,
) {
    val photoThumbnailUrl: String
        get() = "https://picsum.photos/seed/${thumbnailUrl.hashCode()}/300"
}
