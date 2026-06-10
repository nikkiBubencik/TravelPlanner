package edu.bu.travelplanner.data.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {

    @Query("SELECT * FROM activities WHERE id = :id")
    suspend fun searchActivityById(id: String): ActivityInLocalDb?

    @Query("SELECT * FROM activities WHERE tripId = :tripId ORDER BY activityDate")
    fun getActivityFlowByTrip(tripId: String): Flow<List<ActivityInLocalDb>>

    @Upsert
    suspend fun upsertActivity(activity: ActivityInLocalDb)

    @Query("DELETE FROM activities WHERE id = :id")
    suspend fun delActivity(id: String)

}
