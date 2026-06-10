package edu.bu.travelplanner.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

/*
This is the Database Entry point
 */
// define database configuration, and the access point to the database
@Database(
    entities = [TripInLocalDb::class, ActivityInLocalDb::class, JournalEntryInLocalDb::class],
    version = 2
)
@TypeConverters(Converters::class)
abstract class TripDatabase: RoomDatabase() {
    abstract fun tripDao(): TripDao
    abstract fun activityDao(): ActivityDao
    abstract fun journalEntryDao(): JournalEntryDao
}
