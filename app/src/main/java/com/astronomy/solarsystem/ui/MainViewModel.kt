package com.astronomy.solarsystem.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astronomy.solarsystem.astronomy.JulianDate
import com.astronomy.solarsystem.astronomy.KeplerEngine
import com.astronomy.solarsystem.astronomy.MoonEngine
import com.astronomy.solarsystem.astronomy.MoonState
import com.astronomy.solarsystem.data.PlanetInfo
import com.astronomy.solarsystem.data.PlanetRepository
import com.astronomy.solarsystem.render.DistanceScaleMode
import com.astronomy.solarsystem.render.PlanetScaleMode
import com.astronomy.solarsystem.render.SceneState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UiState(
    val currentEpochMillis: Long = System.currentTimeMillis(),
    val isPaused: Boolean = false,
    val speedMultiplier: Double = 1.0,
    val planetScaleMode: PlanetScaleMode = PlanetScaleMode.ENHANCED,
    val distanceScaleMode: DistanceScaleMode = DistanceScaleMode.COMPRESSED,
    val selectedPlanet: PlanetInfo = PlanetRepository.PLANETS[2], // Default Earth
    val moonState: MoonState? = null,
    val activeTab: Int = 0
)

class MainViewModel : ViewModel() {
    val sceneState = SceneState()

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        startSimulationLoop()
    }

    private fun startSimulationLoop() {
        viewModelScope.launch {
            var lastTick = System.currentTimeMillis()
            while (true) {
                val now = System.currentTimeMillis()
                val delta = now - lastTick
                lastTick = now

                if (!_uiState.value.isPaused) {
                    val timeAdvance = (delta * _uiState.value.speedMultiplier).toLong()
                    val newTime = _uiState.value.currentEpochMillis + timeAdvance

                    _uiState.update { it.copy(currentEpochMillis = newTime) }
                    sceneState.currentEpochMillis = newTime
                }

                updateAstronomyCalculations(_uiState.value.currentEpochMillis)
                delay(16) // ~60 FPS update loop
            }
        }
    }

    private fun updateAstronomyCalculations(epochMillis: Long) {
        val jd = JulianDate.fromEpochMillis(epochMillis)
        val T = JulianDate.toCenturiesJ2000(jd)

        var sunLon = 0.0
        PlanetRepository.PLANETS.forEach { planet ->
            val pos = KeplerEngine.calculatePosition(planet.orbitalElements, T)
            sceneState.planetPositions[planet.id] = pos.heliocentricPosAU
            if (planet.id == "earth") {
                sunLon = (pos.eclipticLonRad + Math.PI) % (2 * Math.PI)
            }
        }

        val moon = MoonEngine.calculateMoonState(T, sunLon)
        _uiState.update { it.copy(moonState = moon) }
    }

    fun togglePause() {
        _uiState.update { it.copy(isPaused = !it.isPaused) }
        sceneState.isPaused = _uiState.value.isPaused
    }

    fun setSpeedMultiplier(multiplier: Double) {
        _uiState.update { it.copy(speedMultiplier = multiplier) }
        sceneState.timeSpeedMultiplier = multiplier
    }

    fun selectPlanet(planet: PlanetInfo) {
        _uiState.update { it.copy(selectedPlanet = planet) }
        sceneState.selectedPlanetId = planet.id
    }

    fun setPlanetScaleMode(mode: PlanetScaleMode) {
        _uiState.update { it.copy(planetScaleMode = mode) }
        sceneState.planetScaleMode = mode
    }

    fun setDistanceScaleMode(mode: DistanceScaleMode) {
        _uiState.update { it.copy(distanceScaleMode = mode) }
        sceneState.distanceScaleMode = mode
    }

    fun setActiveTab(tab: Int) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun resetToNow() {
        val now = System.currentTimeMillis()
        _uiState.update { it.copy(currentEpochMillis = now) }
        sceneState.currentEpochMillis = now
    }
}
