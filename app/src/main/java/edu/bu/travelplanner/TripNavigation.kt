package edu.bu.travelplanner

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import edu.bu.travelplanner.TravelPlannerDests.ADD_EDIT_TRIP_ROUTE
import edu.bu.travelplanner.TravelPlannerDests.ADD_EDIT_ACTIVITY_ROUTE
import edu.bu.travelplanner.TravelPlannerDests.TRIPS_ROUTE
import edu.bu.travelplanner.TravelPlannerArgs.TRIP_ID_ARG
import edu.bu.travelplanner.TravelPlannerArgs.ACTIVITY_ID_ARG
import edu.bu.travelplanner.TravelPlannerArgs.JOURNAL_ENTRY_ID_ARG
import edu.bu.travelplanner.TravelPlannerScreens.ADD_EDIT_TRIP_SCREEN
import edu.bu.travelplanner.TravelPlannerScreens.ADD_EDIT_ACTIVITY_SCREEN
import edu.bu.travelplanner.TravelPlannerScreens.TRIPS_SCREEN
import edu.bu.travelplanner.TravelPlannerScreens.JOURNAL_ENTRY_SCREEN
import edu.bu.travelplanner.TravelPlannerScreens.ADD_EDIT_JOURNAL_ENTRY_SCREEN
import edu.bu.travelplanner.TravelPlannerDests.JOURNAL_ENTRY_ROUTE
import edu.bu.travelplanner.TravelPlannerDests.ADD_EDIT_JOURNAL_ENTRY_ROUTE
import edu.bu.travelplanner.activityaddedit.ActivityAddEdit
import edu.bu.travelplanner.journalEntryAddEdit.JournalEntryAddEdit
import edu.bu.travelplanner.journalEntryScreen.JournalEntryScreen
import edu.bu.travelplanner.tripAddEdit.TripAddEdit
import edu.bu.travelplanner.trips.TripsScreen

// define all screens, routes and arguments
object TravelPlannerScreens {
    const val TRIPS_SCREEN = "Trips"
    const val ADD_EDIT_TRIP_SCREEN = "addEditTrip"
    const val ADD_EDIT_ACTIVITY_SCREEN = "addEditActivity"
    const val JOURNAL_ENTRY_SCREEN = "journalEntry"
    const val ADD_EDIT_JOURNAL_ENTRY_SCREEN = "addEditJournalEntry"
}

object TravelPlannerArgs {
    const val TRIP_ID_ARG = "tripId"
    const val ACTIVITY_ID_ARG = "activityId"
    const val JOURNAL_ENTRY_ID_ARG = "journalEntryId"
}
object TravelPlannerDests {
    const val TRIPS_ROUTE = TRIPS_SCREEN
    const val ADD_EDIT_TRIP_ROUTE = "$ADD_EDIT_TRIP_SCREEN?$TRIP_ID_ARG={$TRIP_ID_ARG}"
    const val ADD_EDIT_ACTIVITY_ROUTE = "$ADD_EDIT_ACTIVITY_SCREEN/{$TRIP_ID_ARG}?$ACTIVITY_ID_ARG={$ACTIVITY_ID_ARG}"
    const val JOURNAL_ENTRY_ROUTE = "$JOURNAL_ENTRY_SCREEN?$TRIP_ID_ARG={$TRIP_ID_ARG}"
    const val ADD_EDIT_JOURNAL_ENTRY_ROUTE = "$ADD_EDIT_JOURNAL_ENTRY_SCREEN?$TRIP_ID_ARG={$TRIP_ID_ARG}&$JOURNAL_ENTRY_ID_ARG={$JOURNAL_ENTRY_ID_ARG}"
}


@Composable
fun NavGraph(){
    val navController = rememberNavController()
    val backBtn: () -> Unit = { navController.popBackStack() }

    NavHost(navController = navController, startDestination = TRIPS_ROUTE) {
        composable(route = TRIPS_ROUTE) {
            TripsScreen(
                onViewJournalEntries = {
                    navController.navigate(JOURNAL_ENTRY_SCREEN)
                },
                onAddTrip = {
                    navController.navigate(ADD_EDIT_TRIP_SCREEN)
                },
                onSelectTrip = {trip->
                    navController.navigate("$ADD_EDIT_TRIP_SCREEN?$TRIP_ID_ARG=${trip.id}")
                },
            )
        }
        composable(
            route = ADD_EDIT_TRIP_ROUTE,
            arguments = listOf(
                navArgument(TRIP_ID_ARG) {
                    type = NavType.StringType
                    nullable = true
                }),
        ) { entry ->
            val tripId = entry.arguments?.getString(TRIP_ID_ARG)
            if (tripId == null) {
                TripAddEdit(
                    onViewJournalEntries = {
                        navController.navigate(JOURNAL_ENTRY_SCREEN)
                    },
                    backBtn = { navController.navigate(TRIPS_SCREEN)},
                    true,
                    onAdd = {
                        navController.navigate(TRIPS_ROUTE) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                inclusive = true
                            }
                            restoreState = true
                            launchSingleTop = true
                        }
                    },
                    onAddActivity = {
                        navController.navigate("$ADD_EDIT_ACTIVITY_SCREEN/$tripId")
                    },
                    onSelectActivity = { activity ->
                        navController.navigate("$ADD_EDIT_ACTIVITY_SCREEN/$tripId?$ACTIVITY_ID_ARG=${activity.id}")
                    })
            }
            else
                TripAddEdit(onViewJournalEntries = {
                    navController.navigate("$JOURNAL_ENTRY_SCREEN?$TRIP_ID_ARG=$tripId")
                },
                    backBtn = { navController.navigate(TRIPS_SCREEN)}, false, {},
                    onAddActivity = {
                        navController.navigate("$ADD_EDIT_ACTIVITY_SCREEN/$tripId")
                    },
                    onSelectActivity = { activity ->
                        navController.navigate("$ADD_EDIT_ACTIVITY_SCREEN/$tripId?$ACTIVITY_ID_ARG=${activity.id}")
                    })
        }
        composable(
            route = ADD_EDIT_ACTIVITY_ROUTE,
            arguments = listOf(
                navArgument(TRIP_ID_ARG) {
                    type = NavType.StringType
                    nullable = false
                },
                navArgument(ACTIVITY_ID_ARG) {
                    type = NavType.StringType
                    nullable = true
                }),
        ) { entry ->
            val tripId = entry.arguments?.getString(TRIP_ID_ARG)!!
            val activityId = entry.arguments?.getString(ACTIVITY_ID_ARG)

            if (activityId == null) {
                ActivityAddEdit(backBtn = {
                    navController.navigate("$ADD_EDIT_TRIP_SCREEN?$TRIP_ID_ARG=$tripId")
                }, tripId, true)
            }
            else
                ActivityAddEdit(backBtn = {
                    navController.navigate("$ADD_EDIT_TRIP_SCREEN?$TRIP_ID_ARG=$tripId")
                }, tripId, false)
        }
        composable(
            route = JOURNAL_ENTRY_ROUTE,
            arguments = listOf(
                navArgument(TRIP_ID_ARG) {
                    type = NavType.StringType
                    nullable = true
                }),
        ) { entry ->
            val tripId = entry.arguments?.getString(TRIP_ID_ARG)
            if (tripId == null){
                JournalEntryScreen(
                    backBtn = { navController.navigate(TRIPS_SCREEN) },
                    onAddJournalEntry = {
                        navController.navigate("$ADD_EDIT_JOURNAL_ENTRY_SCREEN?$TRIP_ID_ARG=$tripId")
                    },
                    onSelectJournalEntry = { journalEntry ->
                        navController.navigate("$ADD_EDIT_JOURNAL_ENTRY_SCREEN?$TRIP_ID_ARG=${journalEntry.tripId}&$JOURNAL_ENTRY_ID_ARG=${journalEntry.id}")
                    }
                )
            }
            else{
            JournalEntryScreen(
                backBtn = { navController.navigate("$ADD_EDIT_TRIP_SCREEN?$TRIP_ID_ARG=$tripId")},
                onAddJournalEntry = {
                        navController.navigate(ADD_EDIT_JOURNAL_ENTRY_SCREEN)
                },
                onSelectJournalEntry = { journalEntry ->
                    navController.navigate("$ADD_EDIT_JOURNAL_ENTRY_SCREEN?$TRIP_ID_ARG=${journalEntry.tripId}&$JOURNAL_ENTRY_ID_ARG=${journalEntry.id}")
                }
            )

            }
        }
        composable(
            route = ADD_EDIT_JOURNAL_ENTRY_ROUTE,
            arguments = listOf(
                navArgument(TRIP_ID_ARG) {
                    type = NavType.StringType
                    nullable = true
                },
                navArgument(JOURNAL_ENTRY_ID_ARG) {
                    type = NavType.StringType
                    nullable = true
                }),
        ) { entry ->
            val entryId = entry.arguments?.getString(JOURNAL_ENTRY_ID_ARG)
            val tripId = entry.arguments?.getString(TRIP_ID_ARG)

            if (entryId == null) {
                JournalEntryAddEdit(backBtn = {
                    navController.popBackStack()
                },
                    true)
            }
            else
                JournalEntryAddEdit(backBtn = {
                        navController.popBackStack()
                } ,false)
        }
    }
}
