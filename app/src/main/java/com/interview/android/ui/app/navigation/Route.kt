package com.interview.android.ui.app.navigation

sealed class Route(var route: String) {

    object PlacesList: Route("places")

    object PlaceDetails: Route("places/{placeId}") {
        fun createRoute(placeId: String) = "places/$placeId"
    }
}