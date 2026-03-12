package com.dailyquotes.app.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuote(quote: QuoteEntity)

    @Query("SELECT * FROM quotes WHERE id = :id LIMIT 1")
    suspend fun getQuoteById(id: String): QuoteEntity?

    @Query("SELECT * FROM quotes ORDER BY dateShown DESC")
    fun getAllQuotesOrderedByDate(): Flow<List<QuoteEntity>>

    @Transaction
    @Query("""
        SELECT q.* FROM quotes q
        INNER JOIN favorite_quotes f ON q.id = f.quoteId
        ORDER BY f.timestamp DESC
    """)
    fun getFavoriteQuotes(): Flow<List<QuoteEntity>>

    @Query("SELECT * FROM favorite_quotes WHERE quoteId = :quoteId LIMIT 1")
    suspend fun getFavoriteByQuoteId(quoteId: String): FavoriteQuoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteQuoteEntity)

    @Query("DELETE FROM favorite_quotes WHERE quoteId = :quoteId")
    suspend fun deleteFavorite(quoteId: String)

    @Query("DELETE FROM quotes")
    suspend fun deleteAllQuotes()

    @Query("DELETE FROM favorite_quotes")
    suspend fun deleteAllFavorites()
}
