package edu.bu.travelplanner.journalEntryScreen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.bu.travelplanner.TravelPlannerArgs
import edu.bu.travelplanner.data.JournalEntry
import edu.bu.travelplanner.data.JournalEntryRepository
import edu.bu.travelplanner.data.Trip
import edu.bu.travelplanner.data.TripRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class JournalEntriesUiData(
    val journalEntries: List<JournalEntry> = emptyList(),
    val trips: List<Trip> = emptyList()
)
@HiltViewModel
class JournalEntriesViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val journalEntryRepository: JournalEntryRepository,
    private val tripRepository: TripRepository
): ViewModel() {

    private val tripId: String? = savedStateHandle[TravelPlannerArgs.TRIP_ID_ARG]
    
    val uiStateFlow: StateFlow<JournalEntriesUiData> = combine(
        if (tripId.isNullOrEmpty()) {
            journalEntryRepository.getJournalEntryFlow()
        } else {
            journalEntryRepository.getJournalEntryFlowByTrip(tripId)
        },
        tripRepository.getTripsFlow()
    ) { journalEntries, trips ->
        JournalEntriesUiData(journalEntries = journalEntries, trips = trips)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = JournalEntriesUiData()
    )

    fun deleteJournalEntry(id: String) {
        viewModelScope.launch {
            journalEntryRepository.deleteJournalEntry(id)
        }
    }

}
