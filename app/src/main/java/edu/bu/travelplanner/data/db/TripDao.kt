package edu.bu.travelplanner.data.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TripDao {

    @Query("SELECT * FROM trips ORDER BY startDate")
    fun getAllTripsFlow(): Flow<List<TripInLocalDb>>

    @Query("SELECT * FROM trips WHERE id = :id")
    fun searchTripFlowById(id: String): Flow<TripInLocalDb?>

    @Query("SELECT * FROM trips WHERE id = :id")
    suspend fun searchTripById(id: String): TripInLocalDb?

    @Query("SELECT * FROM trips WHERE destination = :dest ORDER BY startDate")
    fun searchTripsFlowByDest(dest: String): Flow<List<TripInLocalDb>>

    @Query("SELECT * FROM trips WHERE destination = :dest ORDER BY startDate")
    suspend fun searchTripsByDest(dest: String): List<TripInLocalDb>

    @Upsert
    suspend fun upsertTrip(trip: TripInLocalDb)

    @Query("DELETE FROM trips WHERE id = :id")
    suspend fun delTrip(id: String)

}
