package com.example.f1catalog

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class LapViewModel : ViewModel() {
    var laps by mutableIntStateOf(0)
        private set

    fun addLap() { laps++ }
    fun reset() { laps = 0 }
}
