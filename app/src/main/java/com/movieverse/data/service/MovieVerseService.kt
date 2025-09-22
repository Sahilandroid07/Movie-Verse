package com.movieverse.data.service

import com.movieverse.data.Routes
import com.movieverse.data.remote.MovieDetailDto
import com.movieverse.data.remote.MovieDiscoverDto
import okhttp3.Route
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Path
import retrofit2.http.Query

private const val MOVIE_ID = "movie_id"
interface MovieVerseService {

    @GET(Routes.MOVIE_DISCOVER)
    suspend fun getMovieDiscover(
        @Header("Authorization") token: String
    ): MovieDiscoverDto

    @GET(Routes.TRENDING_MOVIE)
    suspend fun getTrendingMovies(
        @Header("Authorization") token: String
    ): MovieDiscoverDto

    @GET("${Routes.MOVIE_DETAIL}/{$MOVIE_ID}")
    suspend fun getMovieDetail(
        @Path(MOVIE_ID) movieId: Int,
        @Header("Authorization") token: String,
        @Query("append_to_response") appendToResponse: String = "credits,reviews"
    ): MovieDetailDto
}