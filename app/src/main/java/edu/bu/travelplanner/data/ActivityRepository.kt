package edu.bu.travelplanner.data

import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.flow.Flow
import java.util.Date

interface ActivityRepository {
    suspend fun searchActivityById(id: String): Activity?
    fun getActivityFlowByTrip(tripId: String): Flow<List<Activity>>
    suspend fun addActivity(tripId: String, name: String, activityDate: Date, time: String, location: String, company: String?, notes: String?, color: Color): String
    suspend fun editActivity(id: String, tripId: String, name: String, activityDate: Date, time: String, location: String, company: String?, notes: String?, color: Color)
    suspend fun deleteActivity(id: String)
}
