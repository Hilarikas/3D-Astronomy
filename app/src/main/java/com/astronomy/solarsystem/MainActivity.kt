package com.astronomy.solarsystem

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.astronomy.solarsystem.ui.MainViewModel
import com.astronomy.solarsystem.ui.SolarSystemApp

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SolarSystemApp(viewModel = viewModel)
        }
    }
}
