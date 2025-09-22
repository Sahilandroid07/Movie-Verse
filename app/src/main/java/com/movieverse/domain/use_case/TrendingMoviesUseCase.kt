package com.movieverse.domain.use_case

import com.movieverse.common.Response
import com.movieverse.data.remote.TrendingMoviesDto
import com.movieverse.domain.model.MovieResultDao
import com.movieverse.domain.model.TrendingMoviesDao
import com.movieverse.domain.model.toTrendingMoviesDao
import com.movieverse.domain.repository.MovieVerseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

class TrendingMoviesUseCase @Inject constructor(
    private val repository: MovieVerseRepository
) {
    suspend operator fun invoke(): Flow<Response<List<MovieResultDao>>> {
        return repository.getTrendingMovies()
    }
}