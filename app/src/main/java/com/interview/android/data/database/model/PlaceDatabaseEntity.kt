package com.interview.android.data.database.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.interview.android.data.network.model.PlaceNetworkModel

/**
 * Defines a place entity stored in a database.
 */
@Entity(tableName = "places")
data class PlaceDatabaseEntity(
    @PrimaryKey val id: String,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "description") val description: String?,
    @ColumnInfo(name = "formatted_address") val fullAddress: String?,
    @ColumnInfo(name = "distance") val distance: Int?,
    @ColumnInfo(name = "rating") val rating: Double,
    @ColumnInfo(name = "verified") val verified: Boolean,
    @ColumnInfo(name = "latitude") val latitude: Double?,
    @ColumnInfo(name = "longitude") val longitude: Double?,
    @ColumnInfo(name = "website") val website: String?,
    @ColumnInfo(name = "phone") val phone: String?,
) {

    companion object {

        /**
         * Converts the network model to the database model for persisting
         * by the database data source
         */
        @JvmStatic
        fun from(networkModel: PlaceNetworkModel) = PlaceDatabaseEntity(
            id = networkModel.id,
            name = networkModel.name,
            description = networkModel.description,
            fullAddress = networkModel.location?.fullAddress,
            distance = networkModel.distance,
            rating = networkModel.rating,
            verified = networkModel.verified,
            latitude = networkModel.latitude,
            longitude = networkModel.longitude,
            website = networkModel.website,
            phone = networkModel.phone
        )
    }
}