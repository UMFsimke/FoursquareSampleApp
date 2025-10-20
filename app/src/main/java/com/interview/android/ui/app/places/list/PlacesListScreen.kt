package com.interview.android.ui.app.places.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.StarRate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.interview.android.R

@Composable
fun PlacesListScreen(
    onPlaceClicked: (PlaceListItemViewState) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PlacesListViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            val uiState = viewModel.uiState

            PlacesListTopAppBar(
                searchExpanded = uiState.searchExpanded,
                query = uiState.query,
                onQueryChange = { viewModel.setPlaceNameFilter(it) },
                onExpandedChange = { viewModel.searchExpandedChanged(it) }
            )
        }
    ) { paddingValues ->
        val uiState = viewModel.uiState

        PlacesContent(
            loading = uiState.isLoading,
            places = uiState.items,
            onPlaceClicked = onPlaceClicked,
            onRefresh = {
                //TODO: Add viewModel.refresh()
            },
            modifier = Modifier.padding(paddingValues)
        )

        uiState.errorMessage?.let { message ->
            LaunchedEffect(snackbarHostState, viewModel, message) {
                snackbarHostState.showSnackbar(message)
                viewModel.snackbarMessageShown()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlacesListTopAppBar(
    searchExpanded: Boolean,
    query: String?,
    onQueryChange: (String) -> Unit,
    onExpandedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column() {
        TopAppBar(
            title = { Text(stringResource(R.string.app_name)) },
        )

        Surface(
            modifier = modifier.fillMaxWidth(),
            color = TopAppBarDefaults.topAppBarColors().containerColor
        ) {
            SearchBarDefaults.InputField(
                query = query.orEmpty(),
                onQueryChange = onQueryChange,
                onSearch = { },
                expanded = searchExpanded,
                onExpandedChange = onExpandedChange,
                placeholder = { Text(stringResource(R.string.search)) }
            )
        }
    }
}

@Composable
private fun PlacesContent(
    loading: Boolean,
    places: List<PlaceListItemViewState>,
    onPlaceClicked: (PlaceListItemViewState) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    PullToRefreshBox(
        isRefreshing = places.isEmpty() && loading,
        onRefresh = onRefresh,
        modifier = modifier,
    ) {
        LazyColumn(Modifier.fillMaxSize()) {
            items(places) { place ->
                PlaceRowItem(place, onPlaceClicked)
                HorizontalDivider()
            }

            item {
                //loading indicator as last row while loading new page
                if (loading && places.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceRowItem(
    place: PlaceListItemViewState,
    onPlaceClicked: (PlaceListItemViewState) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(id = R.dimen.generic_2x),
                vertical = dimensionResource(id = R.dimen.generic_2x),
            )
            .clickable { onPlaceClicked(place) }
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = place.name, style = MaterialTheme.typography.titleMedium)

            place.description?.let {
                Text(text = it, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.generic)))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.StarRate,
                    contentDescription = stringResource(R.string.content_description_rating),
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(dimensionResource(id = R.dimen.generic_2x))
                )
                Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.generic_0_5x)))
                Text(
                    text = "%.1f".format(place.rating),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.generic_2x)))
        Text(
            text = "%.1f km".format(place.distanceInKm),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
