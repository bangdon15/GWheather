package com.example.gweather.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.gweather.data.model.HistoryRecord
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserDataStore(private val context: Context) {
    companion object {
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_PASSWORD = stringPreferencesKey("user_password")
        val USER_NAME = stringPreferencesKey("user_name")
        fun historyKey(email: String) = stringPreferencesKey("history_$email")
    }

    suspend fun saveUser(name: String, email: String, pass: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_NAME] = name
            prefs[USER_EMAIL] = email
            prefs[USER_PASSWORD] = pass
        }
    }

    suspend fun saveHistory(email: String, history: List<HistoryRecord>) {
        context.dataStore.edit { prefs ->
            prefs[historyKey(email)] = Json.encodeToString(history)
        }
    }

    val userEmail: Flow<String?> = context.dataStore.data.map { it[USER_EMAIL] }
    val userPassword: Flow<String?> = context.dataStore.data.map { it[USER_PASSWORD] }
    val userName: Flow<String?> = context.dataStore.data.map { it[USER_NAME] }

    fun getHistoryForUser(email: String): Flow<List<HistoryRecord>> {
        return context.dataStore.data.map { prefs ->
            val json = prefs[historyKey(email)] ?: return@map emptyList()
            try {
                Json.decodeFromString<List<HistoryRecord>>(json)
            } catch (e: Exception) {
                emptyList()
            }
        }
    }
}
