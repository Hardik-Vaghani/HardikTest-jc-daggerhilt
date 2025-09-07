package com.example.hardiktestjcdaggerhilt.presentation

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.withStarted
import coil.ImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter
import coil.request.CachePolicy
import coil.request.ImageRequest
import coil.transform.CircleCropTransformation
import coil.transform.RoundedCornersTransformation
import com.example.hardiktestjcdaggerhilt.R
import com.example.hardiktestjcdaggerhilt.common.Constants.TAG
import com.example.hardiktestjcdaggerhilt.domain.model.TvShowResponseItem
import com.example.hardiktestjcdaggerhilt.presentation.theme.HardikTestJCDaggerHiltTheme
import com.example.hardiktestjcdaggerhilt.presentation.ui.tv_show.TvShowState
import com.example.hardiktestjcdaggerhilt.presentation.ui.tv_show.TvShowViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val tvShowViewModel: TvShowViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HardikTestJCDaggerHiltTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {

                    Box(modifier = Modifier.fillMaxSize()) {
                        val tvShowState = tvShowViewModel.tvShowResponse
                        if (tvShowState.value.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .width(16.dp)
                                    .height(16.dp)
                                    .align(Alignment.Center),
                                color = MaterialTheme.colorScheme.primary,
                                strokeWidth = 1.dp,
                                trackColor = MaterialTheme.colorScheme.background
                            )

                        } else if (tvShowState.value.error.isNotEmpty()) {
                            Toast.makeText(LocalContext.current, "Error", Toast.LENGTH_SHORT).show()
                            Text(text = "No data found")
                        } else {
                            TvShowList(tvShowResponse = tvShowState)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TvShowList(tvShowResponse: State<TvShowState>) {
    val tvShowState by tvShowResponse
    LazyColumn {
        items(tvShowState.tvShows) { tvShow ->

            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .wrapContentWidth()
            ) {
                val imageUrl = tvShow.image
                Image(
                    painter = rememberAsyncImagePainter(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(data = imageUrl.original) //"https://static.tvmaze.com/uploads/images/original_untouched/81/202627.jpg"
                            .apply(block = fun ImageRequest.Builder.() {
                                this.transformations(RoundedCornersTransformation(16f))
                                    .memoryCacheKey(key = imageUrl.original)
                                    .placeholder(drawableResId = R.drawable.ic_launcher_foreground)
                                    .error(drawableResId = R.drawable.ic_launcher_foreground)
                                    .crossfade(enable = true)
                                    .crossfade(1000)
                            }).build(),
                    ),
                    contentDescription = stringResource(R.string.image_description),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.clip(RectangleShape)
                )
                Text(
                    text = tvShow.name,
                    modifier = Modifier
                        .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 16.dp)
                        .fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HardikTestJCDaggerHiltTheme {
        Greeting("Android")

    }
}

