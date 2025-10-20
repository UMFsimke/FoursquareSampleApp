package com.interview.android.data.network.api

import com.interview.android.data.network.model.PlaceNetworkModel
import com.interview.android.data.network.model.PlaceResultsNetworkModel
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PlacesApi {

    @GET("places/search")
    suspend fun findPlaces(
        @Query("query") query: String?,
        @Query("ll") latitudeAndLongitude: String?,
        @Query("radius") radius: Int?,
        @Query("limit") count: Int?,
    ): PlaceResultsNetworkModel

    @GET("places/{id}")
    suspend fun getPlaceDetails(
        @Path("id") placeId: String
    ): PlaceNetworkModel
}