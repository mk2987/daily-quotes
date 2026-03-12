package com.dailyquotes.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [QuoteEntity::class, FavoriteQuoteEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class QuotesDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
}
