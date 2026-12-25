package com.soft.ktorapicalldemo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soft.ktorapicalldemo.data.ApiService
import com.soft.ktorapicalldemo.model.DummyImage
import io.ktor.client.plugins.ResponseException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface ImageUiState {
    data object Loading : ImageUiState
    data class Success(val images: List<DummyImage>) : ImageUiState
    data class Error(val message: String) : ImageUiState
}

class ImageViewModel : ViewModel() {

    private val apiService = ApiService()

    private val _uiState = MutableStateFlow<ImageUiState>(ImageUiState.Loading)
    val uiState: StateFlow<ImageUiState> = _uiState.asStateFlow()

    init {
        loadImages()
    }

    fun loadImages() {
        viewModelScope.launch {
            _uiState.value = ImageUiState.Loading
            _uiState.value = try {
                ImageUiState.Success(apiService.getImages())
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                ImageUiState.Error("Could not reach the server. Check your internet connection.")
            } catch (e: ResponseException) {
                ImageUiState.Error("Server error: ${e.response.status.value}")
            } catch (e: Exception) {
                ImageUiState.Error("Could not read the response: ${e.message}")
            }
        }
    }
}
