package com.movieverse.domain.model

import com.movieverse.data.remote.MovieDiscoverDto
import com.movieverse.data.remote.MovieResultDto
import com.movieverse.data.remote.TrendingMoviesDto
import com.movieverse.data.remote.TrendingMoviesResultDto

data class TrendingMoviesDao(
    val page: Int?,
    val results: List<TrendingMoviesResultDao>?,
    val totalPages: Int?,
    val totalResults: Int?
)

data class TrendingMoviesResultDao(
    val adult: Boolean?,
    val backdropPath: String?,
    val genreIds: List<Int>?,
    val id: Int?,
    val originalLanguage: String?,
    val originalTitle: String?,
    val overview: String?,
    val popularity: Double?,
    val posterPath: String?,
    val releaseDate: String?,
    val title: String?,
    val video: Boolean?,
    val voteAverage: Double?,
    val voteCount: Int?
)

fun TrendingMoviesDto.toTrendingMoviesDao(): TrendingMoviesDao {
    return TrendingMoviesDao(
        page = page,
        results = results?.map { it.toTrendingMoviesResultDao() },
        totalPages = totalPages,
        totalResults = totalResults
    )
}

fun TrendingMoviesResultDto.toTrendingMoviesResultDao(): TrendingMoviesResultDao {
    return TrendingMoviesResultDao (
        adult = adult,
        backdropPath = backdropPath,
        genreIds = genreIds,
        id = id,
        originalLanguage = originalLanguage,
        originalTitle = originalTitle,
        overview = overview,
        popularity = popularity,
        posterPath = posterPath,
        releaseDate = releaseDate,
        title = title,
        video = video,
        voteAverage = voteAverage,
        voteCount = voteCount
    )
}