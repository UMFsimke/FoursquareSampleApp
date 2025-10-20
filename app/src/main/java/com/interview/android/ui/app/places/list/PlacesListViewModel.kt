package com.interview.android.ui.app.places.list

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.interview.android.data.model.PlaceFilter
import com.interview.android.data.repository.ResourceState
import com.interview.android.data.repository.place.PlacesRepository
import com.interview.android.ui.utils.Utils.Companion.parseErrorMessage
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

private class MutablePlacesListUiState : PlacesListUiState {
    override var items: List<PlaceListItemViewState> by mutableStateOf(emptyList())
    override var query: String? by mutableStateOf(null)
    override var searchExpanded: Boolean by mutableStateOf(false)
    override var isLoading: Boolean by mutableStateOf(true)
    override var errorMessage: String? by mutableStateOf(null)
}

@HiltViewModel
class PlacesListViewModel @Inject constructor(
    @param:ApplicationContext private val context: dagger.Lazy<Context>,
    private val savedStateHandle: SavedStateHandle,
    private val placesRepository: PlacesRepository,
): ViewModel() {

    private companion object {
        // Used to save the current filtering in SavedStateHandle.
        const val PLACES_NAME_FILTER_SAVED_STATE_KEY = "PLACES_NAME_FILTER_SAVED_STATE_KEY"
    }

    private val _uiState = MutablePlacesListUiState()
    val uiState: PlacesListUiState = _uiState

    private val queryNameSavedFilter = savedStateHandle.getStateFlow<String?>(
        key = PLACES_NAME_FILTER_SAVED_STATE_KEY,
        initialValue = null
    )

    @OptIn(FlowPreview::class)
    private val filterStream = queryNameSavedFilter
        .debounce(timeoutMillis = 250) //prevent triggering API calls while user types
        .map { getPlacesFilter(it) }
        .distinctUntilChanged()

    @OptIn(ExperimentalCoroutinesApi::class)
    private val filteredPlacesStream = filterStream
        .flatMapLatest { placesRepository.getPlaces(it) }

    init {
        observeQueryUpdates()
        observePlacesList()
    }

    private fun observeQueryUpdates() {
        viewModelScope.launch {
            queryNameSavedFilter.collect {
                _uiState.query = it
            }
        }
    }

    private fun observePlacesList() {
        viewModelScope.launch {
            filteredPlacesStream.collect {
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
                        _uiState.items = it.data.map(::PlaceListItemViewState)
                    }
                }
            }
        }
    }

    private fun getPlacesFilter(query: String?): PlaceFilter {
        return PlaceFilter(
            nameFilter = query.takeIf { !it.isNullOrBlank() },
            latitudeAndLongitude = null,
        )
    }

    fun setPlaceNameFilter(query: String?) {
        savedStateHandle[PLACES_NAME_FILTER_SAVED_STATE_KEY] = query
    }

    fun snackbarMessageShown() {
        _uiState.errorMessage = null
    }

    fun searchExpandedChanged(isExpanded: Boolean) {
        _uiState.searchExpanded = isExpanded
    }
}