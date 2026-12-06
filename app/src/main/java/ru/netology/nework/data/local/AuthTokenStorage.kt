package ru.netology.nework.data.local

import android.content.Context
import android.content.SharedPreferences
import ru.netology.nework.data.remote.AuthTokenDto

object AuthTokenStorage {

    private const val PREFERENCES_NAME = "auth_preferences"
    private const val USER_ID_KEY = "user_id"
    private const val TOKEN_KEY = "auth_token"

    private lateinit var preferences: SharedPreferences

    fun init(context: Context) {
        preferences = context.applicationContext.getSharedPreferences(
            PREFERENCES_NAME,
            Context.MODE_PRIVATE,
        )
    }

    fun save(authToken: AuthTokenDto) {
        preferences.edit()
            .putLong(USER_ID_KEY, authToken.id)
            .putString(TOKEN_KEY, authToken.token)
            .apply()
    }

    fun get(): AuthTokenDto? {
        if (!preferences.contains(USER_ID_KEY)) {
            return null
        }

        val token = preferences.getString(TOKEN_KEY, null)
            ?: return null

        return AuthTokenDto(
            id = preferences.getLong(USER_ID_KEY, 0L),
            token = token,
        )
    }

    fun getAccessToken(): String? {
        return preferences.getString(TOKEN_KEY, null)
    }

    fun clear() {
        preferences.edit()
            .remove(USER_ID_KEY)
            .remove(TOKEN_KEY)
            .apply()
    }
}