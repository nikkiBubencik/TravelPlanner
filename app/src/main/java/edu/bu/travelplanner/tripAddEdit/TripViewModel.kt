package edu.bu.travelplanner.tripAddEdit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.bu.travelplanner.TravelPlannerArgs
import edu.bu.travelplanner.data.TripRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class TripUiData(
    val destination: String = "",
    val startDate: String = "",
    val endDate: String = "",
    val hotel: String = "",
    val notes: String = "",
    val airline: String = ""
)

@HiltViewModel
class TripViewModel @Inject constructor (
    savedStateHandle: SavedStateHandle,
    private val tripRepository: TripRepository
): ViewModel(){

    private val tripId: String? = savedStateHandle[TravelPlannerArgs.TRIP_ID_ARG]

    private val _uiStateFlow = MutableStateFlow(TripUiData())
    val uiStateFlow: StateFlow<TripUiData> = _uiStateFlow.asStateFlow()

    private val dateFormatter = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())

    init {
        tripId?.let { id ->
            viewModelScope.launch {
                tripRepository.searchTripbyId(id)?.let { trip ->
                    _uiStateFlow.update {
                        it.copy(
                            destination = trip.destination,
                            startDate = dateFormatter.format(trip.startDate),
                            endDate = dateFormatter.format(trip.endDate),
                            hotel = trip.hotel,
                            notes = trip.notes,
                            airline = trip.airline
                        )
                    }
                }
            }
        }
    }

    fun addTrip(destination: String, startDate: String, endDate: String, hotel: String, notes: String, airline: String) {
        viewModelScope.launch {
            val start = tryParse(startDate) ?: Date()
            val end = tryParse(endDate) ?: Date()
            tripRepository.addTrip(destination, start, end, hotel, notes, airline)
        }
    }

    fun updateTrip(destination: String, startDate: String, endDate: String, hotel: String, notes: String, airline: String) {
        tripId?.let { id ->
            viewModelScope.launch {
                val start = tryParse(startDate) ?: Date()
                val end = tryParse(endDate) ?: Date()
                tripRepository.editTrip(id, destination, start, end, hotel, notes, airline)
            }
        }
    }

    private fun tryParse(dateString: String): Date? {
        return try {
            dateFormatter.parse(dateString)
        } catch (e: Exception) {
            null
        }
    }

    fun updateDestination(dest: String){
        _uiStateFlow.update {
            it.copy(destination = dest)
        }
    }

    fun updateStartDate(startDate: String){
        _uiStateFlow.update {
            it.copy(startDate = startDate )
        }
    }
    fun updateEndDate(endDate: String) {
        _uiStateFlow.update {
            it.copy(endDate = endDate)
        }
    }

    fun updateHotel(hotel: String) {
        _uiStateFlow.update {
            it.copy(hotel = hotel)
        }
    }

    fun updateNotes(notes: String) {
        _uiStateFlow.update {
            it.copy(notes = notes)
        }
    }
    fun updateAirline(airline: String) {
        _uiStateFlow.update {
            it.copy(airline = airline)
        }
    }

}
