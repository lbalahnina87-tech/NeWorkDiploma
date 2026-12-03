package ru.netology.nework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.netology.nework.ui.navigation.NeWorkApp
import ru.netology.nework.ui.theme.NeWorkTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            NeWorkTheme {
                NeWorkApp()
            }
        }
    }
}