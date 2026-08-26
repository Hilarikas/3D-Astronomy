package com.astronomy.solarsystem.astronomy

/**
 * NASA / Standish Keplerian elements for a planet.
 * Includes rates of change per Julian century (T).
 */
data class OrbitalElements(
    val a0: Double, val aRate: Double,       // Semi-major axis (AU, AU/cy)
    val e0: Double, val eRate: Double,       // Eccentricity (radians, rate/cy)
    val i0: Double, val iRate: Double,       // Inclination (degrees, deg/cy)
    val L0: Double, val LRate: Double,       // Mean longitude (degrees, deg/cy)
    val w0: Double, val wRate: Double,       // Longitude of perihelion (degrees, deg/cy)
    val node0: Double, val nodeRate: Double  // Longitude of ascending node (degrees, deg/cy)
) {
    fun getAtCenturies(T: Double): KeplerianState {
        val a = a0 + aRate * T
        val e = e0 + eRate * T
        val i = Math.toRadians(i0 + iRate * T)
        val L = Math.toRadians((L0 + LRate * T) % 360.0)
        val w = Math.toRadians((w0 + wRate * T) % 360.0)
        val node = Math.toRadians((node0 + nodeRate * T) % 360.0)
        val M = (L - w) % (2.0 * Math.PI)
        val normalizedM = if (M < 0) M + 2.0 * Math.PI else M
        val argumentOfPerihelion = w - node
        return KeplerianState(a, e, i, normalizedM, argumentOfPerihelion, node)
    }
}

data class KeplerianState(
    val semiMajorAxisAU: Double,
    val eccentricity: Double,
    val inclinationRad: Double,
    val meanAnomalyRad: Double,
    val argPerihelionRad: Double,
    val ascNodeRad: Double
)
