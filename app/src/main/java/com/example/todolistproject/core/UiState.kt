package com.example.todolistproject.core

sealed class UiState<T>(val data: T?, val message: String? = null) {
    class Success<T>(data: T?) : UiState<T>(data)
    class Loading<T>(data: T? = null) : UiState<T>(data)
    class Error<T>(data: T? = null, error: String?) : UiState<T>(data,error)
}