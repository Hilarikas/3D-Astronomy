package com.astronomy.solarsystem.astronomy

import kotlin.math.*

data class MoonState(
    val geocentricPosKm: Vector3D,
    val distanceKm: Double,
    val phaseAngleDeg: Double,
    val illuminatedFraction: Double,
    val phaseName: String,
    val angularDiameterArcmin: Double
)

object MoonEngine {
    /**
     * Low-precision lunar theory for phase, distance, and position relative to Earth.
     * T: Julian centuries since J2000.0.
     */
    fun calculateMoonState(T: Double, sunEclipticLonRad: Double): MoonState {
        val dDays = T * 36525.0

        // Mean longitude of Moon L'
        val Lprime = Math.toRadians((218.316 + 13.176396 * dDays) % 360.0)
        // Mean anomaly of Moon M'
        val Mprime = Math.toRadians((134.963 + 13.064993 * dDays) % 360.0)
        // Moon's mean elongation D
        val D = Math.toRadians((297.850 + 12.190749 * dDays) % 360.0)
        // Moon's argument of latitude F
        val F = Math.toRadians((93.272 + 13.229350 * dDays) % 360.0)

        // Ecliptic longitude & latitude
        val lon = Lprime + Math.toRadians(6.289 * sin(Mprime))
        val lat = Math.toRadians(5.128 * sin(F))
        val distKm = 385001.0 - 20905.0 * cos(Mprime)

        val x = distKm * cos(lat) * cos(lon)
        val y = distKm * cos(lat) * sin(lon)
        val z = distKm * sin(lat)

        // Phase angle i
        val psi = abs(lon - sunEclipticLonRad)
        val phaseAngleDeg = Math.toDegrees(Math.PI - psi) % 360.0
        val illuminatedFraction = (1.0 + cos(Math.PI - psi)) / 2.0

        val phaseName = when {
            illuminatedFraction < 0.03 -> "New Moon"
            illuminatedFraction < 0.45 -> if (sin(lon - sunEclipticLonRad) > 0) "Waxing Crescent" else "Waning Crescent"
            illuminatedFraction < 0.55 -> if (sin(lon - sunEclipticLonRad) > 0) "First Quarter" else "Third Quarter"
            illuminatedFraction < 0.97 -> if (sin(lon - sunEclipticLonRad) > 0) "Waxing Gibbous" else "Waning Gibbous"
            else -> "Full Moon"
        }

        // Angular diameter = 2 * atan(R / d) in arcminutes
        val moonRadiusKm = 1737.4
        val angDiameterRad = 2.0 * atan(moonRadiusKm / distKm)
        val angDiameterArcmin = Math.toDegrees(angDiameterRad) * 60.0

        return MoonState(
            geocentricPosKm = Vector3D(x, y, z),
            distanceKm = distKm,
            phaseAngleDeg = phaseAngleDeg,
            illuminatedFraction = illuminatedFraction,
            phaseName = phaseName,
            angularDiameterArcmin = angDiameterArcmin
        )
    }
}
