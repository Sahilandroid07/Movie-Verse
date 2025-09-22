package com.movieverse.presentation.movie_discover


import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.movieverse.R
import com.movieverse.data.Routes
import com.movieverse.domain.model.MovieResultDao
import com.movieverse.theme_custom.MovieAppTheme
import kotlinx.coroutines.delay

@Composable
fun MovieDiscoverScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieDiscoverViewModel = hiltViewModel(),
    onMovieItemClick: (id: Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var isAutoScroll by remember { mutableStateOf(true) }
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { uiState.movieList?.size ?: 0 }
    )
    val isDragged by pagerState.interactionSource.collectIsDraggedAsState()

    LaunchedEffect(pagerState.currentPage) {
        val listSize = uiState.movieList?.size ?: 0
        if (isDragged) {
            isAutoScroll = false
        } else {
            isAutoScroll = true
            delay(5000)
            with(pagerState) {
                val target = if (currentPage < listSize - 1) currentPage + 1 else 0
                scrollToPage(target)
            }
        }
    }
    Box(modifier = modifier.statusBarsPadding()) {
        AnimatedVisibility(visible = uiState.errorMessage != null) {
            Text(
                text = uiState.errorMessage ?: "Something went wrong",
                style = MovieAppTheme.typography.text_16_500,
                color = MovieAppTheme.colorScheme.textError,
                maxLines = 2,
                modifier = Modifier.align(Alignment.Center)
            )
        }
        AnimatedVisibility(visible = !uiState.isApiLoading && uiState.errorMessage == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .background(color = MovieAppTheme.colorScheme.black.copy(0.8f))
            ) {
                HorizontalPager(
                    state = pagerState,
                    pageSpacing = 8.dp,
                    pageSize = PageSize.Fill
                ) { page ->
                    if (isAutoScroll) {
                        AnimatedContent(
                            targetState = page,
                            label = ""
                        ) { index ->
                            MovieDiscoverTopComponent(
                                modifier = Modifier
                                    .padding(bottom = 40.dp)
                                    .align(Alignment.TopCenter)
                                    .fillMaxWidth()
                                    .fillMaxHeight(0.55f),
                                movie = uiState.movieList?.get(index),
                                onMovieClick = { onMovieItemClick(it) }
                            )
                        }
                    } else {
                        MovieDiscoverTopComponent(
                            modifier = Modifier
                                .padding(bottom = 40.dp)
                                .align(Alignment.TopCenter)
                                .fillMaxWidth()
                                .fillMaxHeight(0.55f),
                            movie = uiState.movieList?.get(page),
                            onMovieClick = { onMovieItemClick(it) }
                        )
                    }
                }
                MovieDiscoverBottomComponent(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .fillMaxHeight(0.45f),
                    movie = uiState.movieList,
                    trendingMovie = uiState.trendingMovieList,
                    onMovieClick = { onMovieItemClick(it) }
                )
            }
        }
    }
    LoadingApiComponent(isApiLoading = uiState.isApiLoading)
}

@Composable
fun MovieDiscoverTopComponent(
    modifier: Modifier = Modifier,
    movie: MovieResultDao?,
    onMovieClick: (id: Int) -> Unit
) {
    val context = LocalContext.current
        val imageRequest = ImageRequest.Builder(context)
            .data("${Routes.BASE_IMAGE_URL}${movie?.posterPath}")
            .crossfade(true)
            .build()
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onMovieClick(movie?.id ?: 0) }
    ) {
        AsyncImage(
            model = imageRequest,
            contentDescription = null,
            modifier = Modifier
                .matchParentSize(),
            contentScale = ContentScale.FillBounds,
            onError = {
                it.result.throwable.printStackTrace()
            },
            placeholder = painterResource(id = R.drawable.movie_bg)
        )
        MovieDiscoverRatingAndTitleComponent(
            title = movie?.title,
            rating = movie?.voteAverage,
            genre = movie?.genreIds,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(bottom = 20.dp)
        )
    }
}

@Composable
fun MovieDiscoverRatingAndTitleComponent(
    modifier: Modifier = Modifier,
    rating: Double?,
    title: String?,
    genre: List<String>?
) {
    Column(
        modifier = modifier
            .padding(16.dp)
    ) {
        CustomRoundShape {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Star",
                    tint = Color.Yellow
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = rating.toString())
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title ?: "",
            style = MovieAppTheme.typography.text_20_500,
            color = MovieAppTheme.colorScheme.white,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(8.dp))
        CustomRoundShape {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                genre?.forEachIndexed { index, text ->
                    if(index != 0) {
                        VerticalDivider(modifier = Modifier.height(16.dp))
                    }
                    Text(
                        text = text,
                        maxLines = 1,
                        modifier = Modifier
                            .padding(6.dp)
                            .weight(1f)
                    )
                    if (index != genre.lastIndex) {
                        VerticalDivider(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
    
}

@Composable
fun CustomRoundShape(
    modifier: Modifier = Modifier,
    shape: Shape = MovieAppTheme.shapes.rounded_corner_24,
    bgColor: Color = MovieAppTheme.colorScheme.black.copy(alpha = 0.8f),
    content: @Composable () -> Unit,
) {
    Card(
        shape = shape,
        colors = CardDefaults.cardColors(
            containerColor = bgColor,
            contentColor = MovieAppTheme.colorScheme.white
        ),
        modifier = modifier
    ) {
        content()
    }
}

@Composable
fun MovieDiscoverBottomComponent(
    modifier: Modifier = Modifier,
    movie: List<MovieResultDao>?,
    trendingMovie: List<MovieResultDao>?,
    onMovieClick: (id: Int) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text(
                    text = "Discover Movies",
                    style = MovieAppTheme.typography.text_20_500,
                    color = MovieAppTheme.colorScheme.white,
                    modifier = Modifier.padding(top = 16.dp)
                )
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Discover more movie"
                    )
                }
            }
            val list = movie ?: emptyList()
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(list) { movie ->
                    MovieDiscoverBottomItemComponent(
                        movie = movie,
                        onMovieClick = onMovieClick
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text(
                    text = "Trending Movies",
                    style = MovieAppTheme.typography.text_20_500,
                    color = MovieAppTheme.colorScheme.white
                )
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Discover more movie"
                    )
                }
            }
            val trendingList = trendingMovie ?: emptyList()
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(trendingList) { movie ->
                    MovieDiscoverBottomItemComponent(
                        movie = movie,
                        onMovieClick = onMovieClick
                    )
                }
            }
        }
        item {
            Spacer(modifier = Modifier.padding(top = 120.dp))
        }
    }
}

@Composable
fun MovieDiscoverBottomItemComponent(
    modifier: Modifier = Modifier,
    movie: MovieResultDao?,
    onMovieClick: (id: Int) -> Unit
) {
    val context = LocalContext.current
    val imageRequest = ImageRequest.Builder(context)
        .data("${Routes.BASE_IMAGE_URL}${movie?.posterPath}")
        .crossfade(true)
        .build()

    Box(
        modifier = modifier
            .size(width = 150.dp, height = 250.dp)
            .clickable { onMovieClick(movie?.id ?: 0) }
    ) {
        AsyncImage(
            model = imageRequest,
            contentDescription = null,
            modifier = Modifier
                .matchParentSize()
                .clip(shape = MovieAppTheme.shapes.rounded_corner_8)
                .shadow(elevation = 4.dp),
            contentScale = ContentScale.Crop
        )
        CustomRoundShape(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.FavoriteBorder,
                contentDescription = "Bookmark",
                modifier = Modifier.padding(4.dp)
            )
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            color = MovieAppTheme.colorScheme.black.copy(alpha = 0.8f),
            contentColor = MovieAppTheme.colorScheme.white,
            shape = MovieAppTheme.shapes.bottom_rounded_corner_32
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = movie?.title ?: "",
                    maxLines = 1
                )
            }
        }
    }

}

@Composable
fun LoadingApiComponent(
    modifier: Modifier = Modifier,
    isApiLoading: Boolean
) {
    AnimatedVisibility(
        visible = isApiLoading,
        enter = fadeIn() + expandVertically()
    ) {
        Box(modifier = modifier.fillMaxSize()) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(Alignment.Center)
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary.copy(0.3f)
            ) {}
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieDiscoverPreview() {
    MovieDiscoverRatingAndTitleComponent(
        title = "The Avengers End Game",
        rating = 8.9,
        genre = listOf("Action", "Thrill", "Adventure")
    )
}
