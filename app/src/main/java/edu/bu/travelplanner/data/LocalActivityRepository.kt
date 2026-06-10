package edu.bu.travelplanner.data

import androidx.compose.ui.graphics.Color
import edu.bu.travelplanner.data.db.ActivityDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalActivityRepository @Inject constructor(
    private val localDb: ActivityDao
): ActivityRepository {

    override suspend fun searchActivityById(id: String): Activity? {
        return localDb.searchActivityById(id)?.toModel()
    }

    override fun getActivityFlowByTrip(tripId: String): Flow<List<Activity>> {
        return localDb.getActivityFlowByTrip(tripId).map { it.toModel() }
    }

    override suspend fun addActivity(
        tripId: String,
        name: String,
        activityDate: Date,
        time: String,
        location: String,
        company: String?,
        notes: String?,
        color: Color
    ): String {
        val id = UUID.randomUUID().toString()
        val activity = Activity(id, tripId, name, activityDate, time, location, company, notes, color)
        localDb.upsertActivity(activity.toLocal())
        return id
    }

    override suspend fun editActivity(
        id: String,
        tripId: String,
        name: String,
        activityDate: Date,
        time: String,
        location: String,
        company: String?,
        notes: String?,
        color: Color
    ) {
        val activity = Activity(id, tripId, name, activityDate, time, location, company, notes, color)
        localDb.upsertActivity(activity.toLocal())
    }

    override suspend fun deleteActivity(id: String) {
        localDb.delActivity(id)
    }

}
