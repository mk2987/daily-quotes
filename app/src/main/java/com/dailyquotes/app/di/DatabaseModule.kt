package com.dailyquotes.app.di

import android.content.Context
import androidx.room.Room
import com.dailyquotes.app.data.local.database.QuoteDao
import com.dailyquotes.app.data.local.database.QuotesDatabase
import com.dailyquotes.app.util.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideQuotesDatabase(@ApplicationContext context: Context): QuotesDatabase {
        return Room.databaseBuilder(
            context,
            QuotesDatabase::class.java,
            Constants.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideQuoteDao(database: QuotesDatabase): QuoteDao {
        return database.quoteDao()
    }
}
