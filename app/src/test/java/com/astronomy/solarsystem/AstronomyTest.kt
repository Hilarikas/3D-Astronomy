package com.astronomy.solarsystem

import com.astronomy.solarsystem.astronomy.JulianDate
import com.astronomy.solarsystem.astronomy.KeplerEngine
import com.astronomy.solarsystem.astronomy.MoonEngine
import com.astronomy.solarsystem.data.PlanetRepository
import org.junit.Assert.*
import org.junit.Test

class AstronomyTest {

    @Test
    fun testJulianDateConversion() {
        // Epoch 2000-01-01 12:00:00 UTC = JD 2451545.0
        val epoch2000Millis = 946728000000L
        val jd = JulianDate.fromEpochMillis(epoch2000Millis)
        assertEquals(2451545.0, jd, 0.01)

        val centuries = JulianDate.toCenturiesJ2000(jd)
        assertEquals(0.0, centuries, 1e-5)
    }

    @Test
    fun testKeplerSolver() {
        // M = E - e*sin(E)
        val M = Math.toRadians(45.0)
        val e = 0.1
        val E = KeplerEngine.solveKepler(M, e)
        val calculatedM = E - e * Math.sin(E)
        assertEquals(M, calculatedM, 1e-6)
    }

    @Test
    fun testEarthPositionCalculation() {
        val earth = PlanetRepository.PLANETS.first { it.id == "earth" }
        val position = KeplerEngine.calculatePosition(earth.orbitalElements, 0.0) // J2000

        // Distance to Sun near J2000 should be ~1.0 AU
        assertEquals(1.0, position.distanceSunAU, 0.05)
        // Velocity near 29.78 km/s
        assertEquals(29.78, position.orbitalVelocityKmS, 1.0)
    }

    @Test
    fun testMoonPhaseCalculation() {
        val moonState = MoonEngine.calculateMoonState(0.0, 0.0)
        assertTrue(moonState.distanceKm > 350000 && moonState.distanceKm < 410000)
        assertNotNull(moonState.phaseName)
    }
}
