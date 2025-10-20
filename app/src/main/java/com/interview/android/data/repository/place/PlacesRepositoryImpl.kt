package com.interview.android.data.repository.place

import com.interview.android.data.database.dao.PlaceDao
import com.interview.android.data.database.model.PlaceDatabaseEntity
import com.interview.android.data.model.Place
import com.interview.android.data.model.PlaceFilter
import com.interview.android.data.network.data_source.NetworkDataSource
import com.interview.android.data.repository.ResourceState
import com.interview.android.di.IoDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

/**
 * Concrete implementation of the [PlacesRepository]
 */
class PlacesRepositoryImpl @Inject constructor(
    private val databaseDataSourceProvider: dagger.Lazy<PlaceDao>,
    private val networkDataSourceProvider: dagger.Lazy<NetworkDataSource>,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
): PlacesRepository {

    private companion object {

        const val MAX_SEARCH_RADIUS_IN_METERS = 20000
        const val PAGE_SIZE = 50
    }

    private val databaseDataSource by lazy {
        databaseDataSourceProvider.get()
    }

    private val networkDataSource by lazy {
        networkDataSourceProvider.get()
    }

    override fun getPlaces(filter: PlaceFilter): Flow<ResourceState<List<Place>>> {
        return databaseDataSource.getAll()
            .map {
                if (filter.nameFilter.isNullOrEmpty()) {
                    it
                } else {
                    it.filter { place -> place.name.lowercase().contains(filter.nameFilter) }
                }
            }
            .map { ResourceState.success(it.map(Place::from)) }
            .onStart {
                emit(ResourceState.loading())
                try {
                    refreshPlaces(filter)
                } catch (exception: Exception) {
                    emit(ResourceState.error(exception))
                }
            }
    }

    private suspend fun refreshPlaces(filter: PlaceFilter?) {
        with(ioDispatcher) {
            val newPlaces = networkDataSource.fetchPlaces(
                query = filter?.nameFilter,
                latitudeAndLongitude = filter?.latitudeAndLongitude,
                radiusInMeters = MAX_SEARCH_RADIUS_IN_METERS,
                count = PAGE_SIZE,
            ).results
                .map(PlaceDatabaseEntity::from)

            databaseDataSource.insertAll(newPlaces)
        }
    }

    override fun getPlaceById(id: String): Flow<ResourceState<Place>> {
        return databaseDataSource.findById(id)
            .map(Place::from)
            .map { ResourceState.success(it) }
            .onStart {
                emit(ResourceState.loading())
                try {
                    fetchPlaceById(id)
                } catch (exception: Exception) {
                    emit(ResourceState.error(exception))
                }
            }
    }

    private suspend fun fetchPlaceById(id: String) {
        with(ioDispatcher) {
            val newPlace = networkDataSource.fetchPlaceById(id)
            databaseDataSource.insertAll(
                listOf(PlaceDatabaseEntity.from(newPlace))
            )
        }
    }
}