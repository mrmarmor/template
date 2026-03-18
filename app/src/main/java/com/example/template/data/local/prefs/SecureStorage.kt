package com.example.template.data.local.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extension property for Preferences DataStore
val Context.securePrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "secure_prefs")

// SecureStorage Helper
class SecureStorage(private val context: Context) {
    private val dataStore = context.securePrefsDataStore

    // --- SecureSharedPreferences-like API ---
    suspend fun putSecureValue(key: String, value: String) {
        val encrypted = KeystoreHelper.encrypt(value)
        dataStore.edit { prefs -> prefs[stringPreferencesKey(key)] = encrypted }
    }

    fun getSecureValue(key: String): Flow<String?> {
        return dataStore.data.map { prefs ->
            prefs[stringPreferencesKey(key)]?.let { KeystoreHelper.decrypt(it) }
        }
    }

    suspend fun removeSecureValue(key: String) {
        dataStore.edit { prefs -> prefs.remove(stringPreferencesKey(key)) }
    }

    suspend fun clearAll() {
        dataStore.edit { it.clear() }
    }
}