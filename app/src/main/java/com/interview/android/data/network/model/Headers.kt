package com.interview.android.data.network.model

interface Headers {

    companion object {

        const val AUTHORIZATION_HEADER = "Authorization"
        const val API_VERSION_HEADER = "X-Places-Api-Version"
        const val AUTHORIZATION_HEADER_PREFIX = "Bearer "
        const val API_VERSION_VALUE = "2025-06-17"

        fun bearerToken(token: String): String = "$AUTHORIZATION_HEADER_PREFIX$token"
    }
}