package com.interview.android.ui.app.places.details

import androidx.compose.runtime.Stable

@Stable
interface PlaceDetailsUiState {
    val name: String
    val description: String?
    val address: String?
    val phone: String?
    val website: String?
    val rating: Double?
    val distanceInKm: Double?
    val isLoading: Boolean
    val errorMessage: String?
}