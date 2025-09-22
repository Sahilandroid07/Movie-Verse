package com.movieverse.domain.model

data class MovieDetailDao(
    val adult: Boolean?,
    val backdropPath: String?,
    val budget: Int?,
    val genresId: List<String>?,
    val homepage: String?,
    val id: Int?,
    val imdbId: String?,
    val originCountry: List<String>?,
    val originalLanguage: String?,
    val originalTitle: String?,
    val overview: String?,
    val popularity: Double?,
    val posterPath: String?,
    val productionCountries: List<String>?,
    val releaseDate: String?,
    val revenue: Int?,
    val runtime: Int?,
    val spokenLanguages: List<String>?,
    val status: String?,
    val tagline: String?,
    val cast: List<CastDao>?,
    val title: String?,
    val reviews: List<ReviewsDao>?,
    val video: Boolean?,
    val voteAverage: Double?,
    val voteCount: Int?
)

data class CastDao(
    val gender: String?,
    val id: Int?,
    val name: String?,
    val order: Int?,
    val originalName: String?,
    val popularity: Double?,
    val profilePath: String?
) {
    val names = name ?: ""
    private val nameParts = names.split(" ", limit = 2)
    val firstName = nameParts[0]
    val lastName = nameParts[1]
}

data class ReviewsDao(
    val author: String?,
    val content: String?,
    val id: String?,
    val createdAt: String?,
    val rating: Double?,

)

data class SpokenLanguageDao(
    val englishName: String?,
    val iso6391: String?,
    val name: String?
)
