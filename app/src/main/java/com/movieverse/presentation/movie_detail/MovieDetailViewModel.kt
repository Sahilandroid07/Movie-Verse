package com.movieverse.presentation.movie_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.movieverse.common.Response
import com.movieverse.domain.use_case.MovieDetailUseCase
import com.movieverse.domain.use_case.MovieDiscoverUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val movieDetailUseCase: MovieDetailUseCase,
    private val movieDiscoverUseCase: MovieDiscoverUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(MovieDetailUiState())
    val uiState = _uiState.asStateFlow()

    val id: Int = savedStateHandle.get<Int>("movie_id") ?: -1

    init {
        getMovieDetail()
    }

    private fun getMovieDetail() {
        viewModelScope.launch(Dispatchers.IO) {
            movieDetailUseCase(movieId = id).collectLatest { response ->
                _uiState.update { it.copy(isApiLoading = response is Response.Loading) }
                when(response) {
                    is Response.Error -> {
                        _uiState.update { it.copy(errorMessage = response.message ?: "Something went wrong") }
                    }
                    is Response.Loading -> {}
                    is Response.Success -> {
                        if (id == -1) {
                            _uiState.update { it.copy(errorMessage = response.message ?: "Movie not found!") }
                        } else {
                            _uiState.update { it.copy(movieDetail = response.data) }
                        }
                    }
                }
            }
        }
    }

    fun getMovieList() {
        viewModelScope.launch(Dispatchers.IO) {
            movieDiscoverUseCase().collectLatest { response ->
                _uiState.update { it.copy(isMovieListApiLoading = response is Response.Loading) }
                when(response) {
                    is Response.Error -> {
                        _uiState.update { it.copy(errorMessage = response.message ?: "Something went wrong") }
                    }
                    is Response.Loading -> {}
                    is Response.Success -> {
                        _uiState.update { it.copy(movieList = response.data) }
                    }
                }
            }
        }
    }
}