package com.dailyquotes.app.domain.usecase

import android.content.Context
import android.content.Intent
import com.dailyquotes.app.R
import com.dailyquotes.app.domain.model.Quote
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class ShareQuoteUseCase @Inject constructor(
    @ApplicationContext private val context: Context
) {
    operator fun invoke(quote: Quote): Intent {
        val shareText = context.getString(
            R.string.share_quote_format,
            quote.content,
            quote.author
        )

        return Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
    }
}
