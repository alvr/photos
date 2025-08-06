package com.example.photos.data.sources.remote.api

import com.example.photos.data.entities.AlbumEntity
import com.example.photos.data.entities.PhotoEntity
import com.example.photos.data.entities.UserEntity
import retrofit2.http.GET

interface PlaceholderApiClient {
    @GET("albums")
    suspend fun getAlbums(): List<AlbumEntity>

    @GET("photos")
    suspend fun getPhotos(): List<PhotoEntity>

    @GET("users")
    suspend fun getUsers(): List<UserEntity>
}