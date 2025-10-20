package com.interview.android.data.network.model

import com.google.gson.annotations.SerializedName

data class PlaceNetworkModel(
    @SerializedName("fsq_place_id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String?,
    @SerializedName("latitude") val latitude: Double?,
    @SerializedName("longitude") val longitude: Double?,
    @SerializedName("location") val location: LocationNetworkModel?,
    @SerializedName("distance") val distance: Int?,
    @SerializedName("rating") val rating: Double,
    @SerializedName("verified") val verified: Boolean,
    @SerializedName("website") val website: String?,
    @SerializedName("tel") val phone: String?,
)