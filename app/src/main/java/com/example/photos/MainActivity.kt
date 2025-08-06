package com.example.photos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.photos.ui.navigation.PhotoDetails
import com.example.photos.ui.navigation.Photos
import com.example.photos.ui.photodetail.PhotoDetailScreen
import com.example.photos.ui.photos.PhotosScreen
import com.example.photos.ui.theme.PhotosTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PhotosTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Photos) {
                    composable<Photos> {
                        PhotosScreen(
                            navController = navController,
                        )
                    }
                    composable<PhotoDetails> {
                        val photoDetails: PhotoDetails = it.toRoute()
                        PhotoDetailScreen(url = photoDetails.url)
                    }
                }
            }
        }
    }
}
