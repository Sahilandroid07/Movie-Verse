package com.movieverse.domain.model

import com.movieverse.common.genreId.GenreConstants
import com.movieverse.data.remote.MovieDiscoverDto
import com.movieverse.data.remote.MovieResultDto

data class MovieDiscoverDao(
    val page: Int?,
    val results: List<MovieResultDao>?,
    val totalPages: Int?,
    val totalResults: Int?
)

data class MovieResultDao(
    val adult: Boolean?,
    val backdropPath: String?,
    val genreIds: List<String>?,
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

fun MovieDiscoverDto.toMovieDiscoverDao(): MovieDiscoverDao {
    return MovieDiscoverDao(
        page = page,
        results = results?.map { it.toMovieResultDao() },
        totalPages = totalPages,
        totalResults = totalResults
    )
}

fun MovieResultDto.toMovieResultDao(): MovieResultDao {
    return MovieResultDao (
        adult = adult,
        backdropPath = backdropPath,
        genreIds = formatGenre(genreIds),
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

private fun formatGenre(genreId: List<Int>?): List<String> {
    return genreId?.map { GenreConstants.getGenreNameById(it) } ?: emptyList()
}