package com.example.photos.ui.photos

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.photos.R
import com.example.photos.domain.model.PhotoModel
import com.example.photos.ui.navigation.NavigationItem
import com.example.photos.ui.navigation.PhotoDetails
import com.example.photos.ui.theme.Dimensions
import com.example.photos.ui.theme.PhotosTheme

@Composable
fun PhotosScreen(
    navController: NavController,
    viewModel: PhotosViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    PhotosScreen(
        state = state,
        intent = viewModel::intent,
        navigate = navController::navigate,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PhotosScreen(
    state: State,
    intent: (PhotosIntent) -> Unit,
    navigate: (NavigationItem) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.photos_title)) },
            )
        },
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(
                start = Dimensions.small,
                end = Dimensions.small,
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding()
            ),
            verticalArrangement = Arrangement.spacedBy(Dimensions.small),
            modifier = Modifier
                .fillMaxSize()
                .testTag("PhotosList")
        ) {
            itemsIndexed(
                items = state.photos,
                key = { _, photo -> photo.id },
            ) { index, photo ->
                PhotoCard(
                    modifier = Modifier.testTag("PhotoCard$index"),
                    photo = photo,
                    onClick = { navigate(PhotoDetails(photo.photoThumbnailUrl)) },
                    onLikeClick = { intent(PhotosIntent.LikePhoto(photo.id)) }
                )
            }
        }
    }
}

@Composable
private fun PhotoCard(
    photo: PhotoModel,
    onClick: () -> Unit,
    onLikeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                modifier = Modifier.size(100.dp),
                model =
                    ImageRequest.Builder(LocalContext.current)
                        .data(photo.photoThumbnailUrl)
                        .crossfade(true)
                        .build(),
                contentDescription = photo.title,
            )
            Column(
                modifier = Modifier.padding(Dimensions.small),
            ) {
                Description(R.drawable.ic_image, photo.title)
                Description(R.drawable.ic_album, photo.albumId.toString())
                Row(
                    modifier = Modifier.padding(top = Dimensions.small),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        modifier = Modifier
                            .weight(1f)
                            .testTag("LikesCount"),
                        text = "Likes ${photo.likes}",
                        style = MaterialTheme.typography.bodySmall,
                    )
                    Button(
                        modifier = Modifier.testTag("LikeButton"),
                        onClick = onLikeClick,
                    ) {
                        Text(
                            text = "Like",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Description(
    @DrawableRes icon: Int,
    text: String,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(Dimensions.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.surfaceTint,
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PhotosScreenPreview() {
    PhotosTheme {
        PhotosScreen(
            state =
                State(
                    photos =
                        listOf(
                            PhotoModel(
                                1,
                                id = 1,
                                title = "Photo 1",
                                thumbnailUrl = "url",
                                likes = 0
                            ),
                            PhotoModel(
                                2,
                                id = 2,
                                title = "Photo 2",
                                thumbnailUrl = "url1",
                                likes = 1
                            ),
                            PhotoModel(
                                3,
                                id = 3,
                                title = "Photo 3",
                                thumbnailUrl = "url2",
                                likes = 2
                            ),
                        ),
                ),
            intent = {},
            navigate = {}
        )
    }
}
