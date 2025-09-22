package com.movieverse.presentation.movie_detail

import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.model.MovieResultDao

data class MovieDetailUiState(
    val movieDetail: MovieDetailDao? = null,
    val errorMessage: String? = null,
    val isApiLoading: Boolean = false,
    val isMovieListApiLoading: Boolean= false,
    val movieList: List<MovieResultDao>? = emptyList()
)
