package com.interview.android.data.model

import com.interview.android.data.database.model.PlaceDatabaseEntity

/**
 * Defines an external place entity that users can search for and interact with.
 */
data class Place(
    val id: String,
    val name: String,
    val description: String?,
    val fullAddress: String?,
    val phone: String?,
    val website: String?,
    val distance: Int?,
    val rating: Double,
    val verified: Boolean,
) {

    companion object {

        /**
         * Converts the database model to the external model for use
         * by layers external to the data layer
         */
        @JvmStatic
        fun from(databaseEntity: PlaceDatabaseEntity) = Place(
            id = databaseEntity.id,
            name = databaseEntity.name,
            description = databaseEntity.description,
            fullAddress = databaseEntity.fullAddress,
            phone = databaseEntity.phone,
            website = databaseEntity.website,
            distance = databaseEntity.distance,
            rating = databaseEntity.rating,
            verified = databaseEntity.verified
        )
    }

    val distanceInKm: Double?
        get() {
            return distance?.let { it / 1000.0 }
        }
}