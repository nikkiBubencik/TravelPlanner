package edu.bu.travelplanner.activities

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.bu.travelplanner.TravelPlannerArgs
import edu.bu.travelplanner.data.Activity
import edu.bu.travelplanner.data.ActivityRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ActivitiesUiData(
    val activities: List<Activity> = emptyList(),
)
@HiltViewModel
class ActivitiesViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val activityRepository: ActivityRepository
): ViewModel() {

    private val tripId: String = (savedStateHandle[TravelPlannerArgs.TRIP_ID_ARG] ?: "")
    val uiStateFlow: StateFlow<ActivitiesUiData> = activityRepository
        .getActivityFlowByTrip(tripId)
        .map { activities -> ActivitiesUiData(activities = activities) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ActivitiesUiData()
        )

    fun deleteActivity(id: String) {
        viewModelScope.launch {
            activityRepository.deleteActivity(id)
        }
    }

}