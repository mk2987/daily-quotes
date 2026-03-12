package com.dailyquotes.app.di

import android.content.Context
import com.dailyquotes.app.data.fallback.FallbackQuotes
import com.dailyquotes.app.data.local.preferences.QuotePreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideQuotePreferences(@ApplicationContext context: Context): QuotePreferences {
        return QuotePreferences(context)
    }

    @Provides
    @Singleton
    fun provideFallbackQuotes(): FallbackQuotes {
        return FallbackQuotes
    }
}
