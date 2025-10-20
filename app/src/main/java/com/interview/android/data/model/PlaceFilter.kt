package com.interview.android.data.model

data class PlaceFilter(
    val nameFilter: String?,
    val latitudeAndLongitude: Pair<Double, Double>?,
)