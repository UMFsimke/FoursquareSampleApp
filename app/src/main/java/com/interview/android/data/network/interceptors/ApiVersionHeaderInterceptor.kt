package com.interview.android.data.network.interceptors

import com.interview.android.data.network.model.Headers
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

/**
 * Adds API version header that is required by the Foursquare API
 */
class ApiVersionHeaderInterceptor @Inject constructor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        //TODO: Possible improvement, we shouldn't add token to ALL calls but only to those that are pointing to our API
        return chain.request()
            .newBuilder()
            .header(Headers.API_VERSION_HEADER, Headers.API_VERSION_VALUE)
            .build()
            .let { chain.proceed(it) }
    }
}

