package com.interview.android.ui.app.places.list

import androidx.compose.runtime.Stable
import com.interview.android.data.model.Place

@Stable
interface PlacesListUiState {
    val items: List<PlaceListItemViewState>
    val searchExpanded: Boolean
    val query: String?
    val isLoading: Boolean
    val errorMessage: String?
}

@Stable
data class PlaceListItemViewState(
    val id: String,
    val name: String,
    val description: String?,
    val rating: Double?,
    val distanceInKm: Double?
) {

    constructor(place: Place): this(
        id = place.id,
        name = place.name,
        description = place.description,
        rating = place.rating,
        distanceInKm = place.distanceInKm
    )
}