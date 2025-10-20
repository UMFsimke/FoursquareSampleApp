package com.interview.android.data.repository

/**
 * A generic class that holds latest result and state of a resource
 */
sealed class ResourceState<out T> {
    object Loading: ResourceState<Nothing>()

    data class Error(val error: Exception) : ResourceState<Nothing>()

    data class Success<out T>(val data: T) : ResourceState<T>()

    companion object {

        @JvmStatic
        fun <T> success(data: T): ResourceState<T> {
            return Success(data)
        }

        @JvmStatic
        fun <T> loading(): ResourceState<T> {
            return Loading
        }

        @JvmStatic
        fun <T> error(error: Exception): ResourceState<T> {
            return Error(error)
        }
    }
}