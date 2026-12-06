package ru.netology.nework.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.netology.nework.data.local.AuthTokenStorage
import ru.netology.nework.data.remote.ApiClient
import ru.netology.nework.data.remote.AuthTokenDto

object AuthRepository {

    private val api = ApiClient.authApi

    private val _authToken = MutableStateFlow<AuthTokenDto?>(null)
    val authToken = _authToken.asStateFlow()

    fun restoreSession() {
        _authToken.value = AuthTokenStorage.get()
    }

    suspend fun signIn(
        login: String,
        password: String,
    ) {
        val result = api.authenticate(
            login = login,
            password = password,
        )

        AuthTokenStorage.save(result)
        _authToken.value = result
    }

    suspend fun signUp(
        name: String,
        login: String,
        password: String,
    ) {
        val result = api.register(
            login = login,
            password = password,
            name = name,
        )

        AuthTokenStorage.save(result)
        _authToken.value = result
    }

    fun signOut() {
        AuthTokenStorage.clear()
        _authToken.value = null
    }
}