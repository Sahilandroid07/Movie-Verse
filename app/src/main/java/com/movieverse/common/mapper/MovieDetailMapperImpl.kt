package com.movieverse.common.mapper

import com.movieverse.data.remote.CastDto
import com.movieverse.data.remote.MovieDetailDto
import com.movieverse.domain.model.CastDao
import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.model.ReviewsDao
import com.movieverse.domain.model.SpokenLanguageDao

class MovieDetailMapperImpl : MovieDetailMapper<MovieDetailDao, MovieDetailDto> {
    override fun mapToDomain(dto: MovieDetailDto): MovieDetailDao {
        return MovieDetailDao(
            backdropPath = dto.backdropPath,
            genresId = dto.genres?.map { it?.name ?: "" },
            adult = dto.adult,
            id = dto.id,
            originalTitle = dto.originalTitle,
            originalLanguage = dto.originalLanguage,
            originCountry = dto.originCountry,
            overview = dto.overview,
            popularity = dto.popularity,
            posterPath = dto.posterPath,
            releaseDate = dto.releaseDate,
            revenue = dto.revenue,
            title = dto.title,
            voteAverage = dto.voteAverage,
            voteCount = dto.voteCount,
            video = dto.video,
            cast = toCastDao(dto.credits?.cast ?: emptyList()),
            spokenLanguages = dto.spokenLanguages?.map { it.englishName ?: ""  },
            productionCountries = dto.productionCountries?.map { it.name ?: "" },
            budget = dto.budget,
            homepage = dto.homepage,
            tagline = dto.tagline,
            imdbId = dto.imdbId,
            status = dto.status,
            runtime = dto.runtime,
            reviews = dto.reviews?.results?.map {
                ReviewsDao(
                    author = it?.author,
                    content = it?.content,
                    id = it?.id,
                    createdAt = it?.createdAt,
                    rating = it?.authorDetails?.rating
                )
            }
        )
    }
    private fun toCastDao(castDto: List<CastDto>): List<CastDao> {
        return castDto.map {
            val gender = if (it.gender == 2) "Actor" else "Actress"
            CastDao(
                gender = gender,
                id = it.id,
                name = it.name,
                order = it.order,
                originalName = it.originalName,
                popularity = it.popularity,
                profilePath = it.profilePath
            )
        }
    }
}