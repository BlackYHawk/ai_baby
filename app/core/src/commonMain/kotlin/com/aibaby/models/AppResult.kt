package com.aibaby.models

sealed class AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>()
    data class Error(val kind: ErrorKind, val message: String) : AppResult<Nothing>()
}

enum class ErrorKind { Network, Auth, NotFound, Validation, Storage, Unknown }
