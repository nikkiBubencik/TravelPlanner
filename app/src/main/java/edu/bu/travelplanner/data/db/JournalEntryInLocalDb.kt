package edu.bu.travelplanner.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName="journalEntries")
data class JournalEntryInLocalDb (
    @PrimaryKey
    val id: String,
    var tripId: String = "",
    var entryDate: Date = Date(),
    var entryText: String = ""
)