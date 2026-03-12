package com.dailyquotes.app.util

object Constants {
    // API
    const val BASE_URL = "https://api.quotable.io/"
    const val API_TIMEOUT_SECONDS = 30L

    // Database
    const val DATABASE_NAME = "quotes_database"
    const val DATABASE_VERSION = 1

    // WorkManager
    const val WORK_NAME_DAILY_QUOTE = "daily_quote_work"
    const val WORK_TAG_DAILY_QUOTE = "daily_quote_tag"

    // Notifications
    const val NOTIFICATION_CHANNEL_ID = "daily_quotes_channel"
    const val NOTIFICATION_CHANNEL_NAME = "Daily Quotes"
    const val NOTIFICATION_ID = 1001

    // DataStore
    const val PREFERENCES_NAME = "quote_preferences"
    const val KEY_LAST_SHOWN_DATE = "last_shown_date"
    const val KEY_LAST_QUOTE_ID = "last_quote_id"
    const val KEY_NOTIFICATION_ENABLED = "notification_enabled"
    const val KEY_NOTIFICATION_TIME_HOUR = "notification_time_hour"
    const val KEY_NOTIFICATION_TIME_MINUTE = "notification_time_minute"

    // Default notification time (9:00 AM)
    const val DEFAULT_NOTIFICATION_HOUR = 9
    const val DEFAULT_NOTIFICATION_MINUTE = 0
}
