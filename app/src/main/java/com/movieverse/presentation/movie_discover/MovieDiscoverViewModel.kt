package com.movieverse.presentation.movie_discover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.movieverse.common.Response
import com.movieverse.domain.repository.MovieVerseRepository
import com.movieverse.domain.use_case.MovieDiscoverUseCase
import com.movieverse.domain.use_case.TrendingMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDiscoverViewModel @Inject constructor(
    private val movieDiscoverUseCase: MovieDiscoverUseCase,
    private val trendingMoviesUseCase: TrendingMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MovieDiscoverUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getMovieDiscover()
        getTrendingMovies()
    }

    private fun getMovieDiscover() {
        viewModelScope.launch(Dispatchers.IO) {
            movieDiscoverUseCase().collectLatest { response ->
                _uiState.update { it.copy(isApiLoading = response is Response.Loading) }
                when(response) {
                    is Response.Error -> {
                        _uiState.update { it.copy(errorMessage = response.message)}
                    }
                    is Response.Loading -> {}
                    is Response.Success -> {
                        _uiState.update { it.copy(movieList = response.data) }
                    }
                }
            }
        }

    }

    private fun getTrendingMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            trendingMoviesUseCase().collectLatest { response ->
                _uiState.update { it.copy(isApiLoading = response is Response.Loading) }
                when(response) {
                    is Response.Error -> {
                        _uiState.update { it.copy(errorMessage = response.message) }
                    }
                    is Response.Loading -> {}
                    is Response.Success -> {
                        _uiState.update { it.copy(trendingMovieList = response.data) }
                    }
                }
            }
        }
    }

//    fun getMovieDiscover() {
//        viewModelScope.launch(Dispatchers.IO) {
//            repository.getMovieDiscover().collectLatest { response ->
//                _uiState.update { it.copy(isApiLoading = response is Response.Loading) }
//                when(response) {
//                    is Response.Error -> {
//                        _uiState.update { it.copy(errorMessage = response.message) }
//                    }
//                    is Response.Loading -> {}
//                    is Response.Success -> {
//                        _uiState.update { it.copy(movieList = response.data) }
//                    }
//                }
//            }
//        }
//    }
//
//    private fun getTrendingMovies() {
//        viewModelScope.launch(Dispatchers.IO) {
//            repository.getTrendingMovies().collectLatest { response ->
//                _uiState.update { it.copy(isApiLoading = response is Response.Loading) }
//                when(response) {
//                    is Response.Error -> {
//                        _uiState.update { it.copy(errorMessage = response.message) }
//                    }
//                    is Response.Loading -> {}
//                    is Response.Success -> {
//                        _uiState.update { it.copy(trendingMovieList = response.data) }
//                    }
//                }
//            }
//        }
//    }
}