package com.interview.android.data.repository.place

import com.interview.android.data.model.Place
import com.interview.android.data.model.PlaceFilter
import com.interview.android.data.repository.ResourceState
import kotlinx.coroutines.flow.Flow

interface PlacesRepository {

    fun getPlaces(filter: PlaceFilter): Flow<ResourceState<List<Place>>>
    fun getPlaceById(id: String): Flow<ResourceState<Place>>
}