package edu.bu.travelplanner.journalEntryAddEdit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.bu.travelplanner.TravelPlannerArgs
import edu.bu.travelplanner.data.JournalEntryRepository
import edu.bu.travelplanner.data.Trip
import edu.bu.travelplanner.data.TripRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

data class EntryUiData(
    val tripId: String = "",
    val entryDate:  Date = Date(),
    val entryText: String = "",
    val allTrips: List<Trip> = emptyList()
)

@HiltViewModel
class JournalEntryViewModel @Inject constructor (
    savedStateHandle: SavedStateHandle,
    private val journalEntryRepository: JournalEntryRepository,
    private val tripRepository: TripRepository

): ViewModel(){

    private val tripId: String = savedStateHandle[TravelPlannerArgs.TRIP_ID_ARG] ?: ""
    private val entryId: String? = savedStateHandle[TravelPlannerArgs.JOURNAL_ENTRY_ID_ARG]

    private val _uiStateFlow = MutableStateFlow(EntryUiData(tripId = tripId))
    val uiStateFlow: StateFlow<EntryUiData> = _uiStateFlow.asStateFlow()

    init {
        viewModelScope.launch {
            tripRepository.getTripsFlow().collect { trips ->
                _uiStateFlow.update {
                    it.copy(allTrips = trips)
                }
            }
        }

        entryId?.let { id ->
            viewModelScope.launch {
                journalEntryRepository.searchJournalEntryById(id)?.let { entry ->
                    _uiStateFlow.update {
                        it.copy(
                            tripId = entry.tripId,
                            entryDate = entry.entryDate,
                            entryText = entry.entryText,
                        )
                    }
                }
            }
        }
    }

    fun addJournalEntry(tripId: String, entryDate: Date, entryText: String){
        viewModelScope.launch {
            journalEntryRepository.addJournalEntry(tripId, entryDate, entryText)
        }
    }

    fun updateJournalEntry (tripId: String, entryDate: Date, entryText: String){
        entryId?.let { id ->
            viewModelScope.launch {
                journalEntryRepository.editJournalEntry(id, tripId, entryDate, entryText)
            }
        }
    }

    fun updateEntryDate(entryDate: Date){
        _uiStateFlow.update {
            it.copy(entryDate = entryDate)
        }
    }

    fun updateEntryText(entryText: String){
        _uiStateFlow.update {
            it.copy(entryText = entryText)
        }
    }

    fun updateTripId(tripId: String){
        _uiStateFlow.update {
            it.copy(tripId = tripId)
        }
    }

}
