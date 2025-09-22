package com.movieverse.data.di

import com.movieverse.common.mapper.MovieDetailMapper
import com.movieverse.common.mapper.MovieDetailMapperImpl
import com.movieverse.common.mapper.MovieDiscoveryMapper
import com.movieverse.common.mapper.MovieDiscoveryMapperImpl
import com.movieverse.data.Routes
import com.movieverse.data.remote.MovieDetailDto
import com.movieverse.data.remote.MovieDiscoverDto
import com.movieverse.data.repositoryImpl.MovieVerseRepositoryImpl
import com.movieverse.data.service.MovieVerseService
import com.movieverse.domain.model.MovieDetailDao
import com.movieverse.domain.model.MovieResultDao
import com.movieverse.domain.repository.MovieVerseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMovieVerseApi(): MovieVerseService {
        return Retrofit.Builder()
            .baseUrl(Routes.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MovieVerseService::class.java)
    }

    @Provides
    @Singleton
    fun provideMovieVerseMapper(): MovieDiscoveryMapper<List<MovieResultDao>, MovieDiscoverDto> = MovieDiscoveryMapperImpl()

    @Provides
    @Singleton
    fun providesMovieDetailMapper(): MovieDetailMapper<MovieDetailDao, MovieDetailDto> = MovieDetailMapperImpl()

    @Provides
    @Singleton
    fun provideMovieDiscoverRepository(
        service: MovieVerseService,
        movieDiscoveryMapper: MovieDiscoveryMapper<List<MovieResultDao>, MovieDiscoverDto>,
        movieDetailMapper: MovieDetailMapper<MovieDetailDao, MovieDetailDto>
    ): MovieVerseRepository {
        return MovieVerseRepositoryImpl(service, movieDiscoveryMapper, movieDetailMapper)
    }
}