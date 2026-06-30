package com.krlcfr.retromochiapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.krlcfr.retromochiapi.ui.screens.CharacterScreen
import com.krlcfr.retromochiapi.ui.theme.RetroMochiApiTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetroMochiApiTheme {
                CharacterScreen()
            }
        }
    }
}