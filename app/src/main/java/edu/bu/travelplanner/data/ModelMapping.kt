package edu.bu.travelplanner.data

import androidx.compose.ui.graphics.Color
import edu.bu.travelplanner.data.db.ActivityInLocalDb
import edu.bu.travelplanner.data.db.JournalEntryInLocalDb
import edu.bu.travelplanner.data.db.TripInLocalDb

fun Trip.toLocal() = TripInLocalDb(
    id = id,
    destination = destination,
    startDate = startDate,
    endDate = endDate,
    hotel = hotel,
    notes = notes,
    airline = airline
)

@JvmName("tripListToLocal")
fun List<Trip>.toLocal() = map(Trip::toLocal)

fun TripInLocalDb.toModel() = Trip(
    id = id,
    destination = destination,
    startDate = startDate,
    endDate = endDate,
    hotel = hotel,
    notes = notes,
    airline = airline
)

@JvmName("tripListToModel")
fun List<TripInLocalDb>.toModel() = map (TripInLocalDb::toModel)

fun Activity.toLocal() = ActivityInLocalDb(
    id = id,
    tripId = tripId,
    name = name,
    activityDate = activityDate,
    time = time,
    location = location,
    company = company,
    notes = notes,
    color = color.value.toLong()
)

@JvmName("activityListToLocal")
fun List<Activity>.toLocal() = map(Activity::toLocal)

fun ActivityInLocalDb.toModel() = Activity(
    id = id,
    tripId = tripId,
    name = name,
    activityDate = activityDate,
    time = time,
    location = location,
    company = company,
    notes = notes,
    color = Color(color.toULong())
)

@JvmName("activityListToModel")
fun List<ActivityInLocalDb>.toModel() = map (ActivityInLocalDb::toModel)

fun JournalEntry.toLocal() = JournalEntryInLocalDb(
    id = id,
    tripId = tripId,
    entryDate = entryDate,
    entryText = entryText
)

@JvmName("journalEntryListToLocal")
fun List<JournalEntry>.toLocal() = map(JournalEntry::toLocal)

fun JournalEntryInLocalDb.toModel() = JournalEntry(
    id = id,
    tripId = tripId,
    entryDate = entryDate,
    entryText = entryText
)

@JvmName("journalEntryListToModel")
fun List<JournalEntryInLocalDb>.toModel() = map (JournalEntryInLocalDb::toModel)
