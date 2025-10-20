package com.interview.android.ui.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.interview.android.ui.app.places.details.PlaceDetailsScreen
import com.interview.android.ui.app.places.list.PlacesListScreen

@Composable
fun PlacesAppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Route.PlacesList.route) {
        composable(Route.PlacesList.route) {
            PlacesListScreen(
                onPlaceClicked = { place ->
                    navController.navigate(Route.PlaceDetails.createRoute(place.id))
                }
            )
        }

        composable(
            route = Route.PlaceDetails.route,
            arguments = listOf(navArgument("placeId") { type = NavType.StringType })
        ) { backStackEntry ->
            PlaceDetailsScreen(
                onBackClicked = { navController.popBackStack() }
            )
        }
    }
}