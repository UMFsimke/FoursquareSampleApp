package com.interview.android.data.network.model

import com.google.gson.annotations.SerializedName

data class LocationNetworkModel(
    @SerializedName("address") val address: String?,
    @SerializedName("locality") val locality: String?,
    @SerializedName("region") val region: String?,
    @SerializedName("postcode") val postcode: String?,
    @SerializedName("post_town") val postTown: String?,
    @SerializedName("country") val country: String?,
    @SerializedName("formatted_address") val fullAddress: String,
)