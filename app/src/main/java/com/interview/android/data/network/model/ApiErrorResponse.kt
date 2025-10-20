package com.interview.android.data.network.model

import com.google.gson.annotations.SerializedName

data class ApiErrorResponse(
    @SerializedName("message") val errorMessage: String?
) {

    fun toHttpException(statusCode: Int): HttpException {
        return HttpException(
            errorCode = statusCode,
            errorMessage = errorMessage
        )
    }
}