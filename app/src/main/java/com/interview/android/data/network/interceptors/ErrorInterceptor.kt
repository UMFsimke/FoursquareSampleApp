package com.interview.android.data.network.interceptors

import com.google.gson.Gson
import com.interview.android.data.network.model.ApiErrorResponse
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

/**
 * Interceptor that tries to parse the API error if API call is not successful
 */
class ErrorInterceptor @Inject constructor(
    private val gson: dagger.Lazy<Gson>,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())
        if (response.isSuccessful) {
            return response
        }

        val errorBody = response.body.string()
        throw parseErrorBody(statusCode = response.code, errorBody = errorBody)
    }

    private fun parseErrorBody(statusCode: Int, errorBody: String): Exception {
        return try {
            //we don't need to handle 401 errors separately as API doesn't support refreshing service keys
            gson.get()
                .fromJson(errorBody, ApiErrorResponse::class.java)
                .toHttpException(statusCode)
        } catch (e: Exception) {
            // this is not Foursquare's API error, we'll handle it later on
            e
        }
    }
}