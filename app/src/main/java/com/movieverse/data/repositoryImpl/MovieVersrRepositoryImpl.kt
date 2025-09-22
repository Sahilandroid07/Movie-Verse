package com.movieverse.data.repositoryImpl

import com.movieverse.common.Response
import com.movieverse.common.mapper.MovieDetailMapper
import com.movieverse.common.mapper.MovieDiscoveryMapper
import com.movieverse.data.Routes
import com.movieverse.data.remote.MovieDetailDto
import com.movieverse.data.remote.MovieDiscoverDto
import com.movieverse.data.service.MovieVerseService
import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.model.MovieResultDao
import com.movieverse.domain.repository.MovieVerseRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MovieVerseRepositoryImpl @Inject constructor(
    private val service: MovieVerseService,
    private val movieVerseMapper: MovieDiscoveryMapper<List<MovieResultDao>, MovieDiscoverDto>,
    private val movieDetailMapper: MovieDetailMapper<MovieDetailDao, MovieDetailDto>
): MovieVerseRepository {

    override suspend fun getMovieDiscover(): Flow<Response<List<MovieResultDao>>> = flow {
        emit(Response.Loading())
        val moviesDto = service.getMovieDiscover(Routes.AUTHORIZATION_TOKEN)
        movieVerseMapper.mapToDomain(moviesDto).apply {
            emit(Response.Success(this))
        }
    }.catch {
        emit(Response.Error(message = it.message ?: "Something went wrong"))
    }

    override suspend fun getTrendingMovies(): Flow<Response<List<MovieResultDao>>> = flow {
        emit(Response.Loading())
        val moviesDto = service.getTrendingMovies(Routes.AUTHORIZATION_TOKEN)
        movieVerseMapper.mapToDomain(moviesDto).apply {
            emit(Response.Success(this))
        }
    }.catch {
        emit(Response.Error(message = it.message ?: "Something went wrong"))
    }

    override suspend fun getMovieDetail(movieId: Int): Flow<Response<MovieDetailDao>> = flow {
        emit(Response.Loading())
        val movieDetailDto = service.getMovieDetail(
            token = Routes.AUTHORIZATION_TOKEN,
            movieId = movieId
        )
        movieDetailMapper.mapToDomain(movieDetailDto).apply {
            emit(Response.Success(this))
        }
    }.catch {
        emit(Response.Error(message = it.message ?: "Something went wrong"))
    }
}

data class MyConsolidatedResponse(
    val discoverMovies: MovieDiscoverDto?,
    val moviesDetail: MovieDetailDto?
)