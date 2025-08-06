package com.example.photos.ui.photos

import com.example.photos.domain.model.PhotoModel
import com.example.photos.domain.usecases.GetPhotosUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PhotosViewModelTest {
    private val testScheduler = TestCoroutineScheduler()

    private val getPhotosUseCase = mockk<GetPhotosUseCase>()

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher(testScheduler))
    }

    @After
    fun teardown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when the ViewModel is initialized, then photos are loaded`() = runTest {
        // given
        val photos = listOf(
            PhotoModel(
                albumId = 1,
                id = 2,
                thumbnailUrl = "url",
                title = "title",
                likes = 0
            )
        )
        coEvery { getPhotosUseCase.invoke() } returns photos

        // when
        val target = PhotosViewModel(getPhotosUseCase)

        // then
        val expected = State(photos = photos)
        val actual = target.state.first()
        assertEquals(expected, actual)
    }
}
