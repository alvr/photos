package com.example.photos.ui.photos

sealed interface PhotosIntent {

    class LikePhoto(val id: Int) : PhotosIntent
}