package com.movieverse.domain.repository

import com.movieverse.common.Response
import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.model.MovieResultDao
import kotlinx.coroutines.flow.Flow

interface MovieVerseRepository {

    suspend fun getMovieDiscover(): Flow<Response<List<MovieResultDao>>>
    suspend fun getTrendingMovies(): Flow<Response<List<MovieResultDao>>>
    suspend fun getMovieDetail(movieId: Int): Flow<Response<MovieDetailDao>>
}