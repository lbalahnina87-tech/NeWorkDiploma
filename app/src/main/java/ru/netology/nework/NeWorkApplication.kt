package ru.netology.nework

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import ru.netology.nework.data.local.AuthTokenStorage

@HiltAndroidApp
class NeWorkApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        AuthTokenStorage.init(this)
    }
}