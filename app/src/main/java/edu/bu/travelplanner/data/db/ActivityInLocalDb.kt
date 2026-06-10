package edu.bu.travelplanner.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName="activities")
data class ActivityInLocalDb (
    @PrimaryKey
    val id: String,
    var tripId: String = "",
    var name: String = "",
    var activityDate: Date = Date(),
    var time: String = "",
    var location: String = "",
    var company: String? = null,
    var notes: String? = null,
    var color: Long = 0xFFBBDEFB
)