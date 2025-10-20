package com.interview.android.data.network.model

import com.google.gson.annotations.SerializedName

data class PlaceResultsNetworkModel(
    @SerializedName("results") val results: List<PlaceNetworkModel>,
)

