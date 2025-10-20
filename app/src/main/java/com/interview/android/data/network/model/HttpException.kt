package com.interview.android.data.network.model

class HttpException(
    val errorCode: Int,
    errorMessage: String?
) : Exception(errorMessage)