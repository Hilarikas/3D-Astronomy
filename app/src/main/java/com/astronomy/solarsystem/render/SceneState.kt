package com.astronomy.solarsystem.render

import com.astronomy.solarsystem.astronomy.Vector3D
import java.util.concurrent.ConcurrentHashMap

enum class PlanetScaleMode {
    REALISTIC, ENHANCED, EDUCATIONAL
}

enum class DistanceScaleMode {
    REALISTIC, COMPRESSED, COMPACT
}

class SceneState {
    @Volatile var currentEpochMillis: Long = System.currentTimeMillis()
    @Volatile var isPaused: Boolean = false
    @Volatile var timeSpeedMultiplier: Double = 1.0 // 1x, 100x, 10000x, etc.

    @Volatile var planetScaleMode: PlanetScaleMode = PlanetScaleMode.ENHANCED
    @Volatile var distanceScaleMode: DistanceScaleMode = DistanceScaleMode.COMPRESSED

    @Volatile var selectedPlanetId: String? = null
    @Volatile var focusedPlanetId: String? = null

    // Calculated positions updated by Astronomy ViewModel/Engine
    val planetPositions = ConcurrentHashMap<String, Vector3D>()
}
