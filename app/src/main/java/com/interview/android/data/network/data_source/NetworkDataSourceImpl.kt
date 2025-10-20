package com.interview.android.data.network.data_source

import com.interview.android.data.network.api.PlacesApi
import com.interview.android.data.network.model.PlaceNetworkModel
import com.interview.android.data.network.model.PlaceResultsNetworkModel
import dagger.Lazy
import javax.inject.Inject
import kotlin.math.min

/**
 * Concrete implementation of the [NetworkDataSource]
 */
class NetworkDataSourceImpl @Inject constructor(
    private val placesApi: Lazy<PlacesApi>,
) : NetworkDataSource {

    private companion object {
        const val MAX_ALLOWED_RADIUS = 100000
    }

    override suspend fun fetchPlaces(
        query: String?,
        latitudeAndLongitude: Pair<Double, Double>?,
        radiusInMeters: Int?,
        count: Int,
    ): PlaceResultsNetworkModel {
        val latitudeAndLongitudeString = latitudeAndLongitude?.let {
            "${it.first},${it.second}"
        }

        val normalizedRadius = radiusInMeters?.let { min(MAX_ALLOWED_RADIUS, it) }
        return placesApi.get().findPlaces(
            query = query,
            latitudeAndLongitude = latitudeAndLongitudeString,
            radius = normalizedRadius,
            count = count,
        )
    }

    override suspend fun fetchPlaceById(id: String): PlaceNetworkModel {
        return placesApi.get().getPlaceDetails(id)
    }
}