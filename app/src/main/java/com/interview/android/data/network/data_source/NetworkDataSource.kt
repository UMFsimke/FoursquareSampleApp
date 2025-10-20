package com.interview.android.data.network.data_source

import com.interview.android.data.network.model.PlaceNetworkModel
import com.interview.android.data.network.model.PlaceResultsNetworkModel

interface NetworkDataSource {

    /**
     * Fetches places that satisfy given filter query
     */
    suspend fun fetchPlaces(
        query: String? = null,
        latitudeAndLongitude: Pair<Double, Double>? = null,
        radiusInMeters: Int? = null,
        count: Int,
    ): PlaceResultsNetworkModel

    /**
     * Fetches place details by its ID
     */
    suspend fun fetchPlaceById(id: String): PlaceNetworkModel
}