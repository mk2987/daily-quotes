package com.dailyquotes.app.domain.repository

import com.dailyquotes.app.domain.model.Quote
import kotlinx.coroutines.flow.Flow

interface QuoteRepository {
    suspend fun getDailyQuote(): Result<Quote>
    suspend fun getRandomQuote(): Result<Quote>
    fun getFavoriteQuotes(): Flow<List<Quote>>
    suspend fun toggleFavorite(quote: Quote)
    fun getQuoteHistory(): Flow<List<Quote>>
    suspend fun getQuoteById(id: String): Quote?
}
