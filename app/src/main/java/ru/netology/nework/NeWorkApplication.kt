package ru.netology.nework

import android.app.Application
import ru.netology.nework.data.local.AuthTokenStorage
import ru.netology.nework.data.repository.AuthRepository

class NeWorkApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        AuthTokenStorage.init(this)
        AuthRepository.restoreSession()
    }
}