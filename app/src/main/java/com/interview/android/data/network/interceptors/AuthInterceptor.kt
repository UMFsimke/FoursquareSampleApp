package com.interview.android.data.network.interceptors

import com.interview.android.data.network.model.Headers
import com.interview.android.data.repository.auth.AuthRepository
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

/**
 * Interceptor used to append Authorization header to network calls.
 */
class AuthInterceptor @Inject constructor(
    private val authRepository: dagger.Lazy<AuthRepository>
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        //TODO: Possible improvement, we shouldn't add token to ALL calls but only to those that are pointing to our API
        return chain.request()
            .newBuilder()
            .header(
                Headers.AUTHORIZATION_HEADER,
                Headers.bearerToken(authRepository.get().jwtToken)
            )
            .build()
            .let { chain.proceed(it) }
    }
}