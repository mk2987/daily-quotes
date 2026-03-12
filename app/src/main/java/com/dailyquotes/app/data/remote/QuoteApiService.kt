package com.dailyquotes.app.data.remote

import retrofit2.http.GET

interface QuoteApiService {
    @GET("random")
    suspend fun getRandomQuote(): QuoteDto
}
