package edu.bu.travelplanner.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName="trips")
data class TripInLocalDb (
    @PrimaryKey
    val id: String,
    var destination: String = "",
    var startDate: Date = Date(),
    var endDate: Date = Date(),
    var hotel: String = "",
    var notes: String = "",
    var airline: String = ""
)