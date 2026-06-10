package edu.bu.travelplanner.data.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalEntryDao {

    @Query("SELECT * FROM journalEntries ORDER BY entryDate")
    fun getAllJournalEntryFlow(): Flow<List<JournalEntryInLocalDb>>

    @Query("SELECT * FROM journalEntries WHERE id = :id")
    suspend fun searchJournalEntryById(id: String): JournalEntryInLocalDb?

    @Query("SELECT * FROM journalEntries WHERE tripId = :tripId ORDER BY entryDate")
    fun getJournalEntryFlowByTrip(tripId: String): Flow<List<JournalEntryInLocalDb>>

    @Upsert
    suspend fun upsertJournalEntry(entry: JournalEntryInLocalDb)

    @Query("DELETE FROM journalEntries WHERE id = :id")
    suspend fun delJournalEntry(id: String)

}
