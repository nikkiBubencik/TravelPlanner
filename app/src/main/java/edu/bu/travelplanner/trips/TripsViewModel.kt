package edu.bu.travelplanner.trips

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.bu.travelplanner.data.Trip
import edu.bu.travelplanner.data.TripRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TripsUiData(
    val trips: List<Trip> = emptyList(),
)

@HiltViewModel
class TripsViewModel @Inject constructor(
    private val tripRepository: TripRepository
): ViewModel() {

    val uiState: StateFlow<TripsUiData> = tripRepository.getTripsFlow()
        .map { TripsUiData(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = TripsUiData()
        )

    fun deleteTrip(tripId: String) {
        viewModelScope.launch {
            tripRepository.deleteTrip(tripId)
        }
    }
}
