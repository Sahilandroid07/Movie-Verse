package com.movieverse.presentation.movie_discover

import com.movieverse.domain.model.MovieResultDao

data class MovieDiscoverUiState(
    val movieList: List<MovieResultDao>? = emptyList(),
    val trendingMovieList: List<MovieResultDao>? = emptyList(),
    val errorMessage: String? = null,
    val isApiLoading: Boolean = false
)