package com.example.photos.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class UserEntity(
    val id: Int,
    val username: String,
)
