package com.dailyquotes.app.data.repository

import com.dailyquotes.app.data.fallback.FallbackQuotes
import com.dailyquotes.app.data.local.database.FavoriteQuoteEntity
import com.dailyquotes.app.data.local.database.QuoteDao
import com.dailyquotes.app.data.local.database.toEntity
import com.dailyquotes.app.data.local.preferences.QuotePreferences
import com.dailyquotes.app.data.remote.QuoteApiService
import com.dailyquotes.app.domain.model.Quote
import com.dailyquotes.app.domain.repository.QuoteRepository
import com.dailyquotes.app.util.DateUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val quoteDao: QuoteDao,
    private val apiService: QuoteApiService,
    private val preferences: QuotePreferences,
    private val fallbackQuotes: FallbackQuotes
) : QuoteRepository {

    // Track recently shown quote IDs to avoid repetition
    private val recentlyShownQuotes = mutableListOf<String>()
    private val maxRecentQuotes = 20 // Remember last 20 quotes

    override suspend fun getDailyQuote(): Result<Quote> {
        return try {
            val today = DateUtils.getTodayTimestamp()
            val lastShownDate = preferences.getLastShownDate()
            val lastQuoteId = preferences.getLastQuoteId()

            // If already shown today, return cached
            if (lastShownDate != null && DateUtils.isSameDay(lastShownDate, today) && lastQuoteId != null) {
                val cached = quoteDao.getQuoteById(lastQuoteId)
                if (cached != null) {
                    val isFavorite = quoteDao.getFavoriteByQuoteId(cached.id) != null
                    return Result.success(cached.toDomain(isFavorite))
                }
            }

            // Fetch new quote
            val quote = try {
                // Try API first
                apiService.getRandomQuote().toDomain()
            } catch (e: Exception) {
                // Fallback to local quotes
                fallbackQuotes.getRandomQuote()
            }

            // Save and mark as shown
            val quoteWithDate = quote.copy(dateShown = today)
            quoteDao.insertQuote(quoteWithDate.toEntity())
            preferences.saveLastShown(today, quote.id)

            // Check if it's a favorite
            val isFavorite = quoteDao.getFavoriteByQuoteId(quote.id) != null

            Result.success(quoteWithDate.copy(isFavorite = isFavorite))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getRandomQuote(): Result<Quote> {
        return try {
            var quote: Quote
            var attempts = 0
            val maxAttempts = 10

            // Keep trying until we get a quote we haven't shown recently
            do {
                quote = try {
                    // Try API first
                    apiService.getRandomQuote().toDomain()
                } catch (e: Exception) {
                    // Fallback to local quotes, excluding recently shown
                    fallbackQuotes.getRandomQuote(excludeIds = recentlyShownQuotes)
                }
                attempts++
            } while (recentlyShownQuotes.contains(quote.id) && attempts < maxAttempts)

            // Track this quote as recently shown
            recentlyShownQuotes.add(quote.id)
            if (recentlyShownQuotes.size > maxRecentQuotes) {
                recentlyShownQuotes.removeAt(0) // Remove oldest
            }

            // Check if it's a favorite
            val isFavorite = quoteDao.getFavoriteByQuoteId(quote.id) != null

            Result.success(quote.copy(isFavorite = isFavorite))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteQuotes(): Flow<List<Quote>> {
        return quoteDao.getFavoriteQuotes().map { entities ->
            entities.map { it.toDomain(isFavorite = true) }
        }
    }

    override suspend fun toggleFavorite(quote: Quote) {
        val favorite = quoteDao.getFavoriteByQuoteId(quote.id)
        if (favorite != null) {
            // Remove from favorites
            quoteDao.deleteFavorite(quote.id)
        } else {
            // Add to favorites
            quoteDao.insertFavorite(FavoriteQuoteEntity(quote.id))
            // Ensure the quote is in the database
            quoteDao.insertQuote(quote.toEntity())
        }
    }

    override suspend fun getQuoteById(id: String): Quote? {
        val entity = quoteDao.getQuoteById(id) ?: return null
        val isFavorite = quoteDao.getFavoriteByQuoteId(id) != null
        return entity.toDomain(isFavorite)
    }
}
