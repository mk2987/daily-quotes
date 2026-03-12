package com.dailyquotes.app.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.dailyquotes.app.domain.usecase.GetDailyQuoteUseCase
import com.dailyquotes.app.util.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class DailyQuoteWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val getDailyQuoteUseCase: GetDailyQuoteUseCase
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            // Fetch the daily quote
            val result = getDailyQuoteUseCase()

            result.fold(
                onSuccess = { quote ->
                    // Show notification with the quote
                    NotificationHelper.showQuoteNotification(applicationContext, quote)
                    Result.success()
                },
                onFailure = {
                    Result.retry()
                }
            )
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
