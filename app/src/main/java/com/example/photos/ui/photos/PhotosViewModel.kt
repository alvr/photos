package com.example.photos.ui.photos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.photos.domain.model.PhotoModel
import com.example.photos.domain.usecases.GetPhotosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted.Companion.WhileSubscribed
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class PhotosViewModel @Inject constructor(
    private val getPhotosUseCase: GetPhotosUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(State())
    val state = _state
        .onSubscribe { loadPhotos() }
        .stateIn(
            scope = viewModelScope,
            started = WhileSubscribed(5_000),
            initialValue = State(),
        )

    fun intent(intent: PhotosIntent) {
        when (intent) {
            is PhotosIntent.LikePhoto -> onLike(intent.id)
        }
    }

    private fun loadPhotos() {
        viewModelScope.launch {
            val photos = getPhotosUseCase()
            _state.update { it.copy(photos = photos) }
        }
    }

    private fun onLike(photoId: Int) {
        _state.update { state ->
            val updatedPhotos = state.photos.map { photo ->
                if (photo.id == photoId) {
                    photo.copy(likes = photo.likes.inc())
                } else {
                    photo
                }
            }

            state.copy(updatedPhotos)
        }
    }
}

fun <T> Flow<T>.onSubscribe(action: () -> Unit): Flow<T> = flow {
    action()
    emitAll(this@onSubscribe)
}

data class State(
    val photos: List<PhotoModel> = emptyList(),
)