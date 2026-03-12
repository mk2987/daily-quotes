package com.dailyquotes.app.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_quotes")
data class FavoriteQuoteEntity(
    @PrimaryKey
    val quoteId: String,
    val timestamp: Long = System.currentTimeMillis()
)
