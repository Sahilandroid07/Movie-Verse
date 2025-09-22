package com.movieverse.common.mapper

import com.movieverse.common.genreId.GenreConstants
import com.movieverse.data.remote.MovieDiscoverDto
import com.movieverse.domain.model.MovieResultDao

class MovieDiscoveryMapperImpl: MovieDiscoveryMapper<List<MovieResultDao>, MovieDiscoverDto> {
    override fun mapToDomain(dto: MovieDiscoverDto): List<MovieResultDao> {
        return dto.results?.map { result ->
            MovieResultDao(
                backdropPath = result.backdropPath,
                adult = result.adult,
                genreIds = formatGenre(result.genreIds),
                id = result.id,
                originalLanguage = result.originalLanguage,
                originalTitle = result.originalTitle,
                overview = result.overview,
                popularity = result.popularity,
                posterPath = result.posterPath,
                releaseDate = result.releaseDate,
                title = result.title,
                video = result.video,
                voteAverage = result.voteAverage,
                voteCount = result.voteCount
            )
        } ?: emptyList()

    }

    private fun formatGenre(genreId: List<Int>?): List<String> {
        return genreId?.map { GenreConstants.getGenreNameById(it) } ?: emptyList()
    }
}