package com.example.core.state

// State model mandated by Kotlin Specialist skill
sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val error: ChatError, val cause: Throwable? = null) : UiState<Nothing>()
}

// [C6] Error handling: typed error enums — never raw strings or generic exceptions.
enum class ChatError {
    NETWORK_ERROR,
    UNAUTHORIZED,
    FILE_TOO_LARGE,
    UNKNOWN_ERROR
}
