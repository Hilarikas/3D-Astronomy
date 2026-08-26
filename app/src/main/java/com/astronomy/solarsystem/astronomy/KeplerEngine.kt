package com.astronomy.solarsystem.astronomy

import kotlin.math.*

data class Vector3D(val x: Double, val y: Double, val z: Double) {
    val length: Double get() = sqrt(x * x + y * y + z * z)

    operator fun minus(other: Vector3D) = Vector3D(x - other.x, y - other.y, z - other.z)
    operator fun plus(other: Vector3D) = Vector3D(x + other.x, y + other.y, z + other.z)
    operator fun times(scale: Double) = Vector3D(x * scale, y * scale, z * scale)
}

data class PlanetaryPosition(
    val heliocentricPosAU: Vector3D,
    val distanceSunAU: Double,
    val orbitalVelocityKmS: Double,
    val eclipticLonRad: Double,
    val eclipticLatRad: Double,
    val raRad: Double,
    val decRad: Double
)

object KeplerEngine {
    private const val GAUSSIAN_GRAVITATIONAL_CONST = 0.01720209895 // AU^(3/2) / day

    /**
     * Solves Kepler's equation M = E - e * sin(E) for Eccentric Anomaly E using Newton-Raphson.
     */
    fun solveKepler(M: Double, e: Double, tolerance: Double = 1e-12): Double {
        var E = M
        var delta: Double
        var count = 0
        do {
            delta = (E - e * sin(E) - M) / (1.0 - e * cos(E))
            E -= delta
            count++
        } while (abs(delta) > tolerance && count < 100)
        return E
    }

    /**
     * Calculates 3D heliocentric ecliptic coordinates (in AU) and equatorial coordinates (RA/Dec).
     */
    fun calculatePosition(elements: OrbitalElements, T: Double): PlanetaryPosition {
        val state = elements.getAtCenturies(T)
        val E = solveKepler(state.meanAnomalyRad, state.eccentricity)

        // True Anomaly (v) and radius r
        val xP = state.semiMajorAxisAU * (cos(E) - state.eccentricity)
        val yP = state.semiMajorAxisAU * sqrt(1.0 - state.eccentricity * state.eccentricity) * sin(E)
        val r = sqrt(xP * xP + yP * yP)

        val v = atan2(yP, xP)
        val u = v + state.argPerihelionRad // Argument of latitude

        // 3D Heliocentric Ecliptic position
        val cosU = cos(u)
        val sinU = sin(u)
        val cosNode = cos(state.ascNodeRad)
        val sinNode = sin(state.ascNodeRad)
        val cosI = cos(state.inclinationRad)
        val sinI = sin(state.inclinationRad)

        val x = r * (cosNode * cosU - sinNode * sinU * cosI)
        val y = r * (sinNode * cosU + cosNode * sinU * cosI)
        val z = r * (sinU * sinI)
        val pos = Vector3D(x, y, z)

        // Vis-viva equation for orbital velocity: v = sqrt(GM * (2/r - 1/a))
        // GM for Sun in AU^3 / s^2:
        val muAU = 1.32712440018e11 / (149597870.7 * 149597870.7 * 149597870.7)
        val muKm = 1.32712440018e11 // km^3 / s^2
        val rKm = r * 149597870.7
        val aKm = state.semiMajorAxisAU * 149597870.7
        val velocityKmS = sqrt(muKm * (2.0 / rKm - 1.0 / aKm))

        val eclipticLon = atan2(y, x).let { if (it < 0) it + 2 * Math.PI else it }
        val eclipticLat = asin(z / r)

        // Obliquity of ecliptic J2000 ~ 23.439281 degrees
        val eps = Math.toRadians(23.439281)
        val ra = atan2(sin(eclipticLon) * cos(eps) - tan(eclipticLat) * sin(eps), cos(eclipticLon)).let {
            if (it < 0) it + 2 * Math.PI else it
        }
        val dec = asin(sin(eclipticLat) * cos(eps) + cos(eclipticLat) * sin(eps) * sin(eclipticLon))

        return PlanetaryPosition(
            heliocentricPosAU = pos,
            distanceSunAU = r,
            orbitalVelocityKmS = velocityKmS,
            eclipticLonRad = eclipticLon,
            eclipticLatRad = eclipticLat,
            raRad = ra,
            decRad = dec
        )
    }
}
