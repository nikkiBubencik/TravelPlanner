package edu.bu.travelplanner.activityaddedit

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.bu.travelplanner.TravelPlannerArgs
import edu.bu.travelplanner.data.ActivityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

data class ActivityUiData(
    val tripId: String = "",
    val name: String = "",
    val activityDate: Date = Date(),
    val time: String = "",
    val location: String = "",
    val company: String? = "",
    val notes: String? = "",
    val color: Color = Color(0xFFBBDEFB)
)

@HiltViewModel
class ActivityViewModel @Inject constructor (
    savedStateHandle: SavedStateHandle,
    private val activityRepository: ActivityRepository
): ViewModel(){

    private val tripId: String = savedStateHandle[TravelPlannerArgs.TRIP_ID_ARG] ?: ""
    private val activityId: String? = savedStateHandle[TravelPlannerArgs.ACTIVITY_ID_ARG]

    private val _uiStateFlow = MutableStateFlow(ActivityUiData(tripId = tripId))
    val uiStateFlow: StateFlow<ActivityUiData> = _uiStateFlow.asStateFlow()

    init {
        activityId?.let { id ->
            viewModelScope.launch {
                activityRepository.searchActivityById(id)?.let { activity ->
                    _uiStateFlow.update {
                        it.copy(
                            tripId = activity.tripId,
                            name = activity.name,
                            activityDate = activity.activityDate,
                            time = activity.time,
                            location = activity.location,
                            company = activity.company,
                            notes = activity.notes,
                            color = activity.color
                        )
                    }
                }
            }
        }
    }

    fun addActivity(tripId: String, name: String, activityDate: Date, time: String, location: String, company: String?, notes: String?, color: Color){
        viewModelScope.launch {
            activityRepository.addActivity(tripId, name, activityDate, time, location, company, notes, color)
        }
    }

    fun updateActivity (tripId: String, name: String, activityDate: Date, time: String, location: String, company: String?, notes: String?, color: Color){
        activityId?.let { id ->
            viewModelScope.launch {
                activityRepository.editActivity(id, tripId, name, activityDate, time, location, company, notes, color)
            }
        }
    }

    fun updateName(name: String){
        _uiStateFlow.update {
            it.copy(name = name)
        }
    }
    fun updateDate(activityDate: Date){
        _uiStateFlow.update {
            it.copy(activityDate = activityDate)
        }
    }
    fun updateTime(time: String){
        _uiStateFlow.update {
            it.copy(time = time)
        }
    }
    fun updateLocation(location: String){
        _uiStateFlow.update {
            it.copy(location = location)
        }
    }
    fun updateCompany(company: String?){
        _uiStateFlow.update {
            it.copy(company = company)
        }
    }
    fun updateNotes(notes: String?){
        _uiStateFlow.update {
            it.copy(notes = notes)
        }
    }

    fun updateColor(color: Color){
        _uiStateFlow.update {
            it.copy(color = color)
        }
        val currentState = _uiStateFlow.value

        activityId?.let { id ->
            viewModelScope.launch {
                activityRepository.editActivity(
                    id,
                    currentState.tripId,
                    currentState.name,
                    currentState.activityDate,
                    currentState.time,
                    currentState.location,
                    currentState.company,
                    currentState.notes,
                    color
                )
            }
        }
    }
}
