package ru.netology.nework.data.repository

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.netology.nework.data.local.AuthTokenStorage
import ru.netology.nework.data.remote.AuthApi
import ru.netology.nework.data.remote.AuthTokenDto

@Singleton
class AuthRepository @Inject constructor(
    private val api: AuthApi,
) {

    private val _authToken = MutableStateFlow(
        AuthTokenStorage.get(),
    )

    val authToken = _authToken.asStateFlow()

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