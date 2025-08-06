package com.example.photos.ui.photos

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.filterToOne
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onChildren
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.navigation.NavController
import com.example.photos.domain.model.PhotoModel
import com.example.photos.domain.usecases.GetPhotosUseCase
import com.example.photos.ui.navigation.PhotoDetails
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.spyk
import io.mockk.verify
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class PhotosScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val navController = mockk<NavController>(relaxed = true)

    private val getPhotosUseCase = mockk<GetPhotosUseCase>()

    private lateinit var viewModel: PhotosViewModel

    @Before
    fun setup() {
        // Mock the getPhotosUseCase to return an empty flow
        coEvery { getPhotosUseCase() } returns listOf(
            PhotoModel(
                albumId = 1,
                id = 1,
                thumbnailUrl = "url1",
                title = "title1",
                likes = 0
            ),
            PhotoModel(
                albumId = 1,
                id = 2,
                thumbnailUrl = "url2",
                title = "title2",
                likes = 0
            )
        )

        viewModel = spyk(
            PhotosViewModel(
                getPhotosUseCase = getPhotosUseCase,
            )
        )
    }

    @Test
    fun listWithoutElements() {
        composeTestRule.setContent {
            MaterialTheme {
                PhotosScreen(
                    navController = navController,
                    viewModel = viewModel,
                )
            }
        }

        composeTestRule.onNodeWithTag("PhotosList").assertIsDisplayed()
    }

    @Test
    fun listWithSomeElements() {
        composeTestRule.setContent {
            MaterialTheme {
                PhotosScreen(
                    navController = navController,
                    viewModel = viewModel,
                )
            }
        }

        composeTestRule.onAllNodes(hasTestTagPrefix("PhotoCard")).assertCountEquals(2)
    }

    @Test
    fun clickOnLikePhoto() {
        composeTestRule.setContent {
            MaterialTheme {
                PhotosScreen(
                    navController = navController,
                    viewModel = viewModel,
                )
            }
        }

        val cardItems = composeTestRule
            .onNodeWithTag("PhotoCard0", useUnmergedTree = true)
            .assertIsDisplayed()
            .onChildren()

        cardItems
            .filterToOne(hasTestTag("LikesCount"))
            .assertTextEquals("Likes 0")

        cardItems
            .filterToOne(hasTestTag("LikeButton"))
            .performClick()

        composeTestRule.waitForIdle()

        cardItems
            .filterToOne(hasTestTag("LikesCount"))
            .assertTextEquals("Likes 1")

        verify { viewModel.intent(any<PhotosIntent.LikePhoto>()) }
    }

    @Test
    fun clickOnPhotoNavigate() {
        val photo = PhotoModel(
            albumId = 1,
            id = 1,
            thumbnailUrl = "url1",
            title = "title1",
            likes = 0
        )

        composeTestRule.setContent {
            MaterialTheme {
                PhotosScreen(
                    navController = navController,
                    viewModel = viewModel,
                )
            }
        }

        composeTestRule
            .onNodeWithTag("PhotoCard0")
            .performClick()

        verify {
            navController.navigate(
                eq(PhotoDetails(photo.photoThumbnailUrl)),
                any(),
                any()
            )
        }
    }
}

private fun hasTestTagPrefix(prefix: String) =
    SemanticsMatcher("${SemanticsProperties.TestTag.name} = '$prefix'") {
        it.config.getOrElseNullable(SemanticsProperties.TestTag) { null }
            ?.startsWith(prefix) == true
    }

