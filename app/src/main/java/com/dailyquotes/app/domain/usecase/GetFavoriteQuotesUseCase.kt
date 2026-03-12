package com.dailyquotes.app.domain.usecase

import com.dailyquotes.app.domain.model.Quote
import com.dailyquotes.app.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteQuotesUseCase @Inject constructor(
    private val repository: QuoteRepository
) {
    operator fun invoke(): Flow<List<Quote>> {
        return repository.getFavoriteQuotes()
    }
}
