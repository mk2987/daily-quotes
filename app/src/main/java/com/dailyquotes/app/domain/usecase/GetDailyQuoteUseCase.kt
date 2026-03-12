package com.dailyquotes.app.domain.usecase

import com.dailyquotes.app.domain.model.Quote
import com.dailyquotes.app.domain.repository.QuoteRepository
import javax.inject.Inject

class GetDailyQuoteUseCase @Inject constructor(
    private val repository: QuoteRepository
) {
    suspend operator fun invoke(): Result<Quote> {
        return repository.getDailyQuote()
    }
}
