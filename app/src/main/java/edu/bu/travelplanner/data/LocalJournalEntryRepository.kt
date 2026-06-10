package edu.bu.travelplanner.data

import edu.bu.travelplanner.data.db.JournalEntryDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalJournalEntryRepository @Inject constructor(
    private val localDb: JournalEntryDao
): JournalEntryRepository {
    override fun getJournalEntryFlow(): Flow<List<JournalEntry>> {
        return localDb.getAllJournalEntryFlow().map { it.toModel() }
    }

    override suspend fun searchJournalEntryById(id: String): JournalEntry? {
        return localDb.searchJournalEntryById(id)?.toModel()
    }

    override fun getJournalEntryFlowByTrip(tripId: String): Flow<List<JournalEntry>> {
        return localDb.getJournalEntryFlowByTrip(tripId).map { it.toModel() }
    }

    override suspend fun addJournalEntry(
        tripId: String,
        entryDate: Date,
        entryText: String
    ): String {
        val id = UUID.randomUUID().toString()
        val entry = JournalEntry(id, tripId, entryDate, entryText)
        localDb.upsertJournalEntry(entry.toLocal())
        return id
    }

    override suspend fun editJournalEntry(
        id: String,
        tripId: String,
        entryDate: Date,
        entryText: String
    ) {
        val entry = JournalEntry(id, tripId, entryDate, entryText)
        localDb.upsertJournalEntry(entry.toLocal())
    }

    override suspend fun deleteJournalEntry(id: String) {
        localDb.delJournalEntry(id)
    }

}
