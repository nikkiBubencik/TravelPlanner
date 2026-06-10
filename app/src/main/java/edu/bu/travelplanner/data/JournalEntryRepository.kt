package edu.bu.travelplanner.data

import kotlinx.coroutines.flow.Flow
import java.util.Date

interface JournalEntryRepository {
    fun getJournalEntryFlow(): Flow<List<JournalEntry>>
    suspend fun searchJournalEntryById(id: String): JournalEntry?
    fun getJournalEntryFlowByTrip(tripId: String): Flow<List<JournalEntry>>
    suspend fun addJournalEntry(tripId: String, entryDate: Date, entryText: String): String
    suspend fun editJournalEntry(id: String, tripId: String, entryDate: Date, entryText: String)
    suspend fun deleteJournalEntry(id: String)
}
