package edu.bu.travelplanner.data

import kotlinx.coroutines.flow.Flow
import java.util.Date

interface TripRepository {
    fun getTripsFlow(): Flow<List<Trip>>
    suspend fun searchTripbyId(tripId: String): Trip?
    suspend fun addTrip(destination: String, startDate: Date, endDate: Date, hotel: String, notes: String, airline: String): String
    suspend fun editTrip(id: String, destination: String, startDate: Date, endDate: Date, hotel: String, notes: String, airline: String)
    suspend fun deleteTrip(id: String)
}