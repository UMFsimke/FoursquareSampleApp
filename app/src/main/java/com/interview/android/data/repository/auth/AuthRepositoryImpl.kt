package com.interview.android.data.repository.auth

import com.interview.android.BuildConfig
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    // JWT token and all other secret API keys should be obtained from the API
    // as that is the only secure place to store a key. Otherwise, app can be easily decompiled
    // and key can get stolen. At least, we should move the key to the AAR implemented using C++
    // as NDK classes are much harder to decompile, but for the test purpose it is sufficient to
    // use BuildConfig
    override val jwtToken: String
        get() = BuildConfig.FOURSQUARE_SERVICE_KEY
}