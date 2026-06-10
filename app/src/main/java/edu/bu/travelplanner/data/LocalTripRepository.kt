package edu.bu.travelplanner.data

import edu.bu.travelplanner.data.db.TripDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalTripRepository @Inject constructor(
    private val localDb: TripDao
): TripRepository {
    override fun getTripsFlow(): Flow<List<Trip>> {
        return localDb.getAllTripsFlow().map { trips ->
            trips.toModel()
        }
    }

    override suspend fun searchTripbyId(tripId: String): Trip? {
        return localDb.searchTripById(tripId)?.toModel()
    }

    override suspend fun addTrip(
        destination: String,
        startDate: Date,
        endDate: Date,
        hotel: String,
        notes: String,
        airline: String
    ): String {
        val tripId = UUID.randomUUID().toString()
        val trip = Trip(tripId, destination, startDate, endDate, hotel, notes, airline)
        localDb.upsertTrip(trip.toLocal())
        return tripId
    }

    override suspend fun editTrip(
        id: String,
        destination: String,
        startDate: Date,
        endDate: Date,
        hotel: String,
        notes: String,
        airline: String
    ) {
        val trip = Trip(id, destination, startDate, endDate, hotel, notes, airline)
        localDb.upsertTrip(trip.toLocal())
    }

    override suspend fun deleteTrip(id: String) {
        localDb.delTrip(id)
    }
}
