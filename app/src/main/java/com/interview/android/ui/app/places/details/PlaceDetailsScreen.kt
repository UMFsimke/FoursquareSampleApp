package com.interview.android.ui.app.places.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.PinDrop
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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
fun PlaceDetailsScreen(
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PlaceDetailsViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() }
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = { PlaceDetailsTopAppBar(onBackClicked = onBackClicked) }
    ) { paddingValues ->
        val uiState = viewModel.uiState

        PlaceDetailsContent(
            loading = uiState.isLoading,
            name = uiState.name,
            description = uiState.description,
            address = uiState.address,
            phone = uiState.phone,
            website = uiState.website,
            rating = uiState.rating,
            distance = uiState.distanceInKm,
            errorMessage = uiState.errorMessage,
            modifier = Modifier.padding(paddingValues)
        )

        // Check for error messages to display on the screen
        uiState.errorMessage?.let { message ->
            if (uiState.name.isEmpty()) {
                LaunchedEffect(snackbarHostState, viewModel, message) {
                    snackbarHostState.showSnackbar(message)
                    viewModel.snackbarMessageShown()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlaceDetailsTopAppBar(
    onBackClicked: () -> Unit,
) {
    TopAppBar(
        title = { Text(stringResource(R.string.place_details_title)) },
        navigationIcon = {
            IconButton(onClick = onBackClicked) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    stringResource(R.string.menu_back)
                )
            }
        },
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun PlaceDetailsContent(
    loading: Boolean,
    name: String,
    description: String?,
    address: String?,
    phone: String?,
    website: String?,
    rating: Double?,
    distance: Double?,
    errorMessage: String?,
    modifier: Modifier = Modifier
) {
    val screenPadding = Modifier.padding(
        horizontal = dimensionResource(id = R.dimen.generic_2x),
        vertical = dimensionResource(id = R.dimen.generic_2x),
    )
    val commonModifier = modifier
        .fillMaxWidth()
        .then(screenPadding)

    if (loading && name.isEmpty()) {
        Box(
            modifier = commonModifier,
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else if (errorMessage != null && name.isEmpty()) {
        Box(
            modifier = commonModifier,
            contentAlignment = Alignment.Center
        ) {
            Text(errorMessage, style = MaterialTheme.typography.headlineMedium)
        }
    } else {
        Column(commonModifier) {
            Text(name, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.generic)))
            description?.let {
                Text(it, style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.generic_2x)))
            }

            address?.let {
                PlaceAddressInfo(address = it)
                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.generic_2x)))
            }

            if (phone != null || website != null) {
                PlaceContactDetails(phone = phone, website = website)
                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.generic_2x)))
            }

            if (rating != null || distance != null) {
                PlaceAdditionalInfo(rating = rating, distance = distance)
                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.generic_2x)))
            }
        }
    }
}

@Composable
private fun PlaceAddressInfo(
    address: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            Icons.Default.PinDrop,
            contentDescription = stringResource(R.string.content_description_contact),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(id = R.dimen.generic_2x))
        )

        Text(
            text = address,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Composable
private fun PlaceContactDetails(
    phone: String?,
    website: String?,
) {
    val text = listOfNotNull(phone, website)
        .reduce { acc, string -> "$acc • $string"}

    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            Icons.Default.PhoneInTalk,
            contentDescription = stringResource(R.string.content_description_contact),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(id = R.dimen.generic_2x))
        )

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Composable
private fun PlaceAdditionalInfo(
    rating: Double?,
    distance: Double?,
) {
    val text = listOfNotNull(
        rating?.let { "%.1f".format(it) },
        distance?.let { "%.1f km".format(distance) }
    ).reduce { acc, string -> "$acc • $string"}

    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            Icons.Default.Star,
            contentDescription = stringResource(R.string.content_description_rating),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(id = R.dimen.generic_2x))
        )

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}
