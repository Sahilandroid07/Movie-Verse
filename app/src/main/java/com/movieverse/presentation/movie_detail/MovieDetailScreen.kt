package com.movieverse.presentation.movie_detail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.movieverse.R
import com.movieverse.data.Routes
import com.movieverse.domain.model.CastDao
import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.model.MovieResultDao
import com.movieverse.domain.model.ReviewsDao
import com.movieverse.presentation.movie_discover.CustomRoundShape
import com.movieverse.presentation.movie_discover.LoadingApiComponent
import com.movieverse.presentation.movie_discover.MovieDiscoverBottomItemComponent
import com.movieverse.theme_custom.MovieAppTheme

@Composable
fun MovieDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieDetailViewModel = hiltViewModel(),
    onMovieItemClick: (Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    Box(modifier = modifier
        .statusBarsPadding()
    ) {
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
                uiState.movieDetail?.let { movieDetails ->
                    MovieDetailTopComponent(
                        movieDetail = movieDetails,
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.4f)
                            .align(Alignment.TopCenter)
                    )
                    MovieDetailBottomComponent(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.6f)
                            .align(Alignment.BottomCenter),
                        movieList = uiState.movieList,
                        movieDetail = uiState.movieDetail,
                        isMovieListLoading = uiState.isMovieListApiLoading,
                        fetchMovie = viewModel::getMovieList,
                        onActorClick = {},
                        onMovieItemClick = {}
                    )
                }
            }
        }
    }
    LoadingApiComponent(isApiLoading = uiState.isApiLoading)
}

@Composable
fun MovieDetailTopComponent(
    modifier: Modifier = Modifier,
    movieDetail: MovieDetailDao
) {
    val context = LocalContext.current
    val imageRequest = ImageRequest.Builder(context = context)
        .data("${Routes.BASE_IMAGE_URL}${movieDetail.posterPath}")
        .crossfade(enable = true)
        .build()

    Box(
        modifier = modifier
            .fillMaxHeight()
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
        MovieDetailRatingAndWatchComponent(
            rating = movieDetail.voteAverage ?: 0.0,
            releaseDate = movieDetail.releaseDate ?: "",
            modifier = Modifier.align(Alignment.BottomStart)
        )
    }
}

@Composable
fun MovieDetailRatingAndWatchComponent(
    modifier: Modifier = Modifier,
    rating: Double,
    releaseDate: String
) {
    Column(
        modifier = modifier
    ) {
        CustomRoundShape(
            modifier = Modifier.padding(16.dp)
        ) {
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
                Spacer(modifier = Modifier.width(4.dp))
                VerticalDivider(modifier = Modifier.height(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = releaseDate,
                    style = MovieAppTheme.typography.text_14_500,
                    color = MovieAppTheme.colorScheme.white
                )
            }
        }
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        color = MovieAppTheme.colorScheme.white,
                        shape = RoundedCornerShape(30.dp)
                    )
            ) {
                Row(
                    modifier = Modifier.padding(4.dp)
                        .align(Alignment.Center),
                    verticalAlignment = Alignment.CenterVertically,

                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "PlayArrow",
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Watch Now",
                        style = MovieAppTheme.typography.text_14_500,
                        color = MovieAppTheme.colorScheme.black
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(
                        color = MovieAppTheme.colorScheme.white,
                        shape = RoundedCornerShape(30.dp)
                    )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(4.dp)
                        .align(Alignment.Center)
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "PlayArrow",
                        tint = MovieAppTheme.colorScheme.purple
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Watch Now",
                        style = MovieAppTheme.typography.text_14_500,
                        color = MovieAppTheme.colorScheme.purple
                    )
                }
            }
        }
    }
}

@Composable
fun MovieDetailBottomComponent(
    modifier: Modifier = Modifier,
    movieList: List<MovieResultDao>?,
    movieDetail: MovieDetailDao?,
    isMovieListLoading: Boolean,
    fetchMovie: () -> Unit,
    onActorClick: () -> Unit,
    onMovieItemClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = modifier
    ) {
        item {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            movieDetail?.genresId?.forEachIndexed { index, item ->
                                Text(
                                    text = item,
                                    style = MovieAppTheme.typography.text_14_500,
                                    color = MovieAppTheme.colorScheme.white
                                )

                                if (index != movieDetail.genresId.lastIndex) {
                                    Text(
                                        text = " \u2022",
                                        style = MovieAppTheme.typography.text_14_500,
                                        color = MovieAppTheme.colorScheme.white
                                    )
                                }
                            }
                        }
                        Text(
                            text = movieDetail?.runtime?.toString() ?: "",
                            style = MovieAppTheme.typography.text_14_500,
                            color = MovieAppTheme.colorScheme.white
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = movieDetail?.title ?: "",
                        style = MovieAppTheme.typography.text_25_500,
                        color = MovieAppTheme.colorScheme.white
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = movieDetail?.overview ?: "",
                        style = MovieAppTheme.typography.text_14_300,
                        color = MovieAppTheme.colorScheme.white
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        listOfIcon.forEachIndexed { index, item ->
                            val bgColor = if (index == listOfIcon.lastIndex) MovieAppTheme.colorScheme.purple
                            else MovieAppTheme.colorScheme.black.copy(alpha = 0.8f)
                            MovieDetailShareAndDownloadComponent(
                                image = item.image,
                                contentDescription = item.contentDescription,
                                bgColor = bgColor
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                       modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Cast & Crew",
                            style = MovieAppTheme.typography.text_16_500,
                            color = MovieAppTheme.colorScheme.white
                        )
                        IconButton(
                            onClick = {}
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "ArrowForward",
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            val castList = movieDetail?.cast ?: emptyList()
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(castList) { cast ->
                    MovieDetailActorItemComponent(
                        cast = cast,
                        modifier = Modifier
                            .clickable {onActorClick()}
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            MovieDetailSpokenLanguageAndCountryComponent(
                modifier = Modifier.padding(horizontal = 16.dp),
                info = movieDetail?.spokenLanguages,
                title = "Spoken language \u2022"
            )
            Spacer(modifier = Modifier.height(8.dp))
            MovieDetailSpokenLanguageAndCountryComponent(
                modifier = Modifier.padding(horizontal = 16.dp),
                info = movieDetail?.productionCountries,
                title = "Production countries \u2022"
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Reviews",
                style = MovieAppTheme.typography.text_20_500,
                color = MovieAppTheme.colorScheme.white,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
            Spacer(modifier = Modifier.height(16.dp))
            MovieDetailReviewsComponent(
                modifier = Modifier.padding(horizontal = 16.dp),
                review = movieDetail?.reviews ?: emptyList()
            )
            Spacer(modifier = Modifier.height(16.dp))
            MovieDetailsMoreLikeThisComponent(
                modifier = Modifier.padding(horizontal = 16.dp),
                movieList = movieList,
                movieClick = onMovieItemClick,
                fetchMovie = fetchMovie,
                isMovieListLoading = isMovieListLoading
            )
        }
    }
}

@Composable
fun MovieDetailShareAndDownloadComponent(
    modifier: Modifier = Modifier,
    image: ImageVector,
    contentDescription: String,
    bgColor: Color
) {
    CustomRoundShape(
        modifier = modifier
            .padding(4.dp),
        shape = CircleShape,
        bgColor = bgColor
    ) {
        Icon(
            imageVector = image,
            contentDescription = contentDescription,
            modifier = Modifier.padding(4.dp)
        )
    }
}

@Composable
fun MovieDetailActorItemComponent(
    modifier: Modifier = Modifier,
    cast: CastDao?
) {
    val context = LocalContext.current
    val imageRequest = ImageRequest.Builder(context = context)
        .data("${Routes.BASE_IMAGE_URL}${cast?.profilePath}")
        .crossfade(enable = true)
        .build()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
    ) {
        AsyncImage(
            model = imageRequest,
            contentDescription = null,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
            onError = {
                it.result.throwable.printStackTrace()
            },
            placeholder = painterResource(id = R.drawable.movie_bg)
        )
        Text(
            text = cast?.gender ?: "",
            style = MovieAppTheme.typography.text_14_300,
            color = MovieAppTheme.colorScheme.white
        )
        Text(
            text = cast?.firstName ?: "",
            style = MovieAppTheme.typography.text_16_300,
            color = MovieAppTheme.colorScheme.white
        )
        Text(
            text = cast?.lastName ?: "",
            style = MovieAppTheme.typography.text_16_300,
            color = MovieAppTheme.colorScheme.white
        )
    }
}

@Composable
fun MovieDetailSpokenLanguageAndCountryComponent(
    modifier: Modifier = Modifier,
    info: List<String>?,
    title: String?
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title ?: "",
            style = MovieAppTheme.typography.text_16_500,
            color = MovieAppTheme.colorScheme.white
        )
        info?.forEach { info ->
            Text(
                text = info,
                style = MovieAppTheme.typography.text_14_300,
                color = MovieAppTheme.colorScheme.white
            )
        }
    }
}

@Composable
fun MovieDetailReviewsComponent(
    modifier: Modifier = Modifier,
    review: List<ReviewsDao>
) {
    val (viewMore, setViewMore) = remember {
        mutableStateOf(false)
    }
    val defaultReview = if (review.size > 3) review.take(3) else review
    val movieReview = if (viewMore) review else defaultReview
    val btnText = if (viewMore) "Collapse" else "More..."

    Column(
        modifier = modifier
    ) {
        movieReview.forEach {
            MovieDetailReviewsItemComponent(review = it)
            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(16.dp))
        }
        TextButton(
            onClick = { setViewMore(!viewMore) }
        ) {
            Text(text = btnText)
        }
    }
}

@Composable
fun MovieDetailReviewsItemComponent(
    modifier: Modifier = Modifier,
    review: ReviewsDao
) {
    Column(modifier = modifier) {
        Text(
            text = "${review.author} \u2022 ${review.createdAt}",
            style = MovieAppTheme.typography.text_14_300,
            color = MovieAppTheme.colorScheme.white
        )
        MovieDetailReviewCollapseComponent(title = review.content ?: "")
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = "Star",
                tint = Color.Yellow
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = review.rating.toString(),
                style = MovieAppTheme.typography.text_14_300,
                color = MovieAppTheme.colorScheme.white
            )
        }
    }
}

@Composable
fun MovieDetailReviewCollapseComponent(
    modifier: Modifier = Modifier,
    collapseValue: Int = 3,
    title: String
) {
    var isExpanded by remember { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        val maxLine = if (isExpanded) Int.MAX_VALUE else collapseValue
        Text(
            text = title,
            style = MovieAppTheme.typography.text_14_300,
            color = MovieAppTheme.colorScheme.white,
            maxLines = maxLine,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.clickable{ isExpanded = !isExpanded }
        )
        val text = if (isExpanded) "See less" else "See more"
        Text(
            text = text,
            style = MovieAppTheme.typography.text_16_500,
            color = MovieAppTheme.colorScheme.purple,
            modifier = Modifier.clickable{ isExpanded = !isExpanded }
        )
    }
}

@Composable
fun MovieDetailsMoreLikeThisComponent(
    modifier: Modifier = Modifier,
    fetchMovie: () -> Unit,
    isMovieListLoading: Boolean,
    movieList: List<MovieResultDao>?,
    movieClick: (Int) -> Unit
) {
    LaunchedEffect(key1 = true) {
        fetchMovie()
    }
    Column(modifier = modifier) {
        Text(
            text = "More like this",
            style = MovieAppTheme.typography.text_20_500,
            color = MovieAppTheme.colorScheme.purple,
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                AnimatedVisibility(visible = isMovieListLoading) {
                    CircularProgressIndicator()
                }
            }
            val listOfItem = movieList ?: emptyList()
            items(listOfItem) { movie ->
                MovieDiscoverBottomItemComponent(
                    movie = movie,
                    onMovieClick = movieClick
                )
            }
        }
        Spacer(modifier = Modifier.padding(top = 100.dp))
    }

}

data class IconList(
    val image: ImageVector,
    val contentDescription: String
)

private val listOfIcon = listOf(
    IconList(
        image = Icons.Default.FavoriteBorder,
        contentDescription = "BookMark"
    ),
    IconList(
        image = Icons.Default.Share,
        contentDescription = "BookMark"
    ),
    IconList(
        image = Icons.AutoMirrored.Filled.Send,
        contentDescription = "BookMark"
    ),
)