package com.astronomy.solarsystem.astronomy

import java.util.Calendar
import java.util.TimeZone

object JulianDate {
    /**
     * Converts a UTC timestamp (milliseconds since epoch) to Julian Date (JD).
     */
    fun fromEpochMillis(epochMillis: Long): Double {
        return (epochMillis / 86400000.0) + 2440587.5
    }

    /**
     * Converts Julian Date to Centuries since J2000.0 epoch (2451545.0).
     */
    fun toCenturiesJ2000(jd: Double): Double {
        return (jd - 2451545.0) / 36525.0
    }

    /**
     * Converts Julian Date to Days since J2000.0 epoch.
     */
    fun toDaysJ2000(jd: Double): Double {
        return jd - 2451545.0
    }

    /**
     * Computes Greenwhich Mean Sidereal Time (GMST) in degrees for a given JD.
     */
    fun gmstDegrees(jd: Double): Double {
        val t = toCenturiesJ2000(jd)
        var gmst = 280.46061837 + 360.98564736629 * (jd - 2451545.0) + 0.000387933 * t * t - (t * t * t) / 38710000.0
        gmst %= 360.0
        if (gmst < 0) gmst += 360.0
        return gmst
    }
}
