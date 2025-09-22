package com.movieverse.domain.use_case

import com.movieverse.common.Response
import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.repository.MovieVerseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieDetailUseCase @Inject constructor(
    private val repository: MovieVerseRepository,
) {
    suspend operator fun invoke(movieId: Int): Flow<Response<MovieDetailDao>> {
        return repository.getMovieDetail(movieId = movieId)
    }
}