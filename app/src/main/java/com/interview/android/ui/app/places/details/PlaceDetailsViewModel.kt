package com.interview.android.ui.app.places.details

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.interview.android.data.repository.ResourceState
import com.interview.android.data.repository.place.PlacesRepository
import com.interview.android.ui.utils.Utils.Companion.parseErrorMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import javax.inject.Inject

private class MutablePlaceDetailsUiState : PlaceDetailsUiState {
    override var name: String by mutableStateOf("")
    override var description: String? by mutableStateOf(null)
    override var address: String? by mutableStateOf(null)
    override var phone: String? by mutableStateOf(null)
    override var website: String? by mutableStateOf(null)
    override var rating: Double? by mutableStateOf(null)
    override var distanceInKm: Double? by mutableStateOf(null)
    override var isLoading: Boolean by mutableStateOf(true)
    override var errorMessage: String? by mutableStateOf(null)
}

@HiltViewModel
class PlaceDetailsViewModel @Inject constructor(
    @param:ApplicationContext private val context: dagger.Lazy<Context>,
    private val savedStateHandle: SavedStateHandle,
    private val placesRepository: PlacesRepository,
): ViewModel() {

    private val _uiState = MutablePlaceDetailsUiState()
    val uiState: PlaceDetailsUiState = _uiState

    private val placeId: String = savedStateHandle["placeId"] ?: ""

    @OptIn(ExperimentalCoroutinesApi::class)
    private val placeDetailsStream = placesRepository.getPlaceById(placeId)

    init {
        observePlaceDetails()
    }

    private fun observePlaceDetails() {
        viewModelScope.launch {
            placeDetailsStream.collect {
                when (it) {
                    is ResourceState.Loading -> {
                        _uiState.isLoading = true
                    }

                    is ResourceState.Error -> {
                        _uiState.isLoading = false
                        _uiState.errorMessage = parseErrorMessage(context, it.error)
                    }

                    is ResourceState.Success -> {
                        _uiState.isLoading = false
                        _uiState.name = it.data.name
                        _uiState.description = it.data.description
                        _uiState.address = it.data.fullAddress
                        _uiState.rating = it.data.rating
                        _uiState.distanceInKm = it.data.distanceInKm
                        _uiState.phone = it.data.phone
                        _uiState.website = it.data.website
                    }
                }
            }
        }
    }

    fun snackbarMessageShown() {
        _uiState.errorMessage = null
    }
}