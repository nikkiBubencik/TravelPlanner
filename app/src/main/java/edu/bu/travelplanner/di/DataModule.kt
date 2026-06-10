package edu.bu.travelplanner.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.bu.travelplanner.data.ActivityRepository
import edu.bu.travelplanner.data.JournalEntryRepository
import edu.bu.travelplanner.data.LocalActivityRepository
import edu.bu.travelplanner.data.LocalJournalEntryRepository
import edu.bu.travelplanner.data.LocalTripRepository
import edu.bu.travelplanner.data.TripRepository
import edu.bu.travelplanner.data.db.TripDao
import edu.bu.travelplanner.data.db.TripDatabase
import edu.bu.travelplanner.data.db.ActivityDao
import edu.bu.travelplanner.data.db.JournalEntryDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindTripRepository(repository: LocalTripRepository): TripRepository

    @Singleton
    @Binds
    abstract fun bindActivityRepository(repository: LocalActivityRepository): ActivityRepository

    @Singleton
    @Binds
    abstract fun bindJournalEntryRepository(repository: LocalJournalEntryRepository): JournalEntryRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideDataBase(@ApplicationContext context: Context): TripDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            TripDatabase::class.java,
            "Trips-db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideTripDao(database: TripDatabase): TripDao = database.tripDao()

    @Provides
    fun provideActivityDao(database: TripDatabase): ActivityDao = database.activityDao()

    @Provides
    fun provideJournalEntryDao(database: TripDatabase): JournalEntryDao = database.journalEntryDao()
}