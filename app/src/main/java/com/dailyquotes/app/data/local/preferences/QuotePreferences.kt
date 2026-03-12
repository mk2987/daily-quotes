package com.dailyquotes.app.data.local.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.dailyquotes.app.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = Constants.PREFERENCES_NAME
)

class QuotePreferences(private val context: Context) {
    private val lastShownDateKey = longPreferencesKey(Constants.KEY_LAST_SHOWN_DATE)
    private val lastQuoteIdKey = stringPreferencesKey(Constants.KEY_LAST_QUOTE_ID)
    private val notificationEnabledKey = booleanPreferencesKey(Constants.KEY_NOTIFICATION_ENABLED)
    private val notificationTimeHourKey = intPreferencesKey(Constants.KEY_NOTIFICATION_TIME_HOUR)
    private val notificationTimeMinuteKey = intPreferencesKey(Constants.KEY_NOTIFICATION_TIME_MINUTE)

    suspend fun getLastShownDate(): Long? {
        return context.dataStore.data.map { preferences ->
            preferences[lastShownDateKey]
        }.first()
    }

    suspend fun getLastQuoteId(): String? {
        return context.dataStore.data.map { preferences ->
            preferences[lastQuoteIdKey]
        }.first()
    }

    suspend fun saveLastShown(date: Long, quoteId: String) {
        context.dataStore.edit { preferences ->
            preferences[lastShownDateKey] = date
            preferences[lastQuoteIdKey] = quoteId
        }
    }

    fun isNotificationEnabled(): Flow<Boolean> {
        return context.dataStore.data.map { preferences ->
            preferences[notificationEnabledKey] ?: true
        }
    }

    suspend fun setNotificationEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[notificationEnabledKey] = enabled
        }
    }

    fun getNotificationTime(): Flow<Pair<Int, Int>> {
        return context.dataStore.data.map { preferences ->
            val hour = preferences[notificationTimeHourKey] ?: Constants.DEFAULT_NOTIFICATION_HOUR
            val minute = preferences[notificationTimeMinuteKey] ?: Constants.DEFAULT_NOTIFICATION_MINUTE
            Pair(hour, minute)
        }
    }

    suspend fun setNotificationTime(hour: Int, minute: Int) {
        context.dataStore.edit { preferences ->
            preferences[notificationTimeHourKey] = hour
            preferences[notificationTimeMinuteKey] = minute
        }
    }
}
