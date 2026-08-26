package com.astronomy.solarsystem.data

import com.astronomy.solarsystem.astronomy.OrbitalElements

data class PlanetInfo(
    val id: String,
    val name: String,
    val colorHex: Long,
    val radiusKm: Double,
    val massKg: Double,
    val gravityMS2: Double,
    val orbitalPeriodDays: Double,
    val rotationPeriodHours: Double,
    val numMoons: Int,
    val hasRings: Boolean,
    val orbitalElements: OrbitalElements,
    val description: String
)

object PlanetRepository {
    val PLANETS = listOf(
        PlanetInfo(
            id = "mercury",
            name = "Mercury",
            colorHex = 0xFFA0A0A0,
            radiusKm = 2439.7,
            massKg = 3.3011e23,
            gravityMS2 = 3.7,
            orbitalPeriodDays = 87.97,
            rotationPeriodHours = 1407.6,
            numMoons = 0,
            hasRings = false,
            orbitalElements = OrbitalElements(
                a0 = 0.38709893, aRate = 0.00000000,
                e0 = 0.20563069, eRate = 0.00002527,
                i0 = 7.00487, iRate = -0.005947,
                L0 = 252.25084, LRate = 149472.67411,
                w0 = 77.45645, wRate = 0.160476,
                node0 = 48.33167, nodeRate = -0.125340
            ),
            description = "The smallest planet in the Solar System and closest to the Sun."
        ),
        PlanetInfo(
            id = "venus",
            name = "Venus",
            colorHex = 0xFFE3BB76,
            radiusKm = 6051.8,
            massKg = 4.8675e24,
            gravityMS2 = 8.87,
            orbitalPeriodDays = 224.70,
            rotationPeriodHours = -5832.5,
            numMoons = 0,
            hasRings = false,
            orbitalElements = OrbitalElements(
                a0 = 0.72333199, aRate = 0.00000000,
                e0 = 0.00677323, eRate = -0.00004938,
                i0 = 3.39471, iRate = -0.000857,
                L0 = 181.97973, LRate = 58517.81538,
                w0 = 131.53298, wRate = 0.002564,
                node0 = 76.68069, nodeRate = -0.277694
            ),
            description = "Second planet from the Sun, spinning in the opposite direction to most planets."
        ),
        PlanetInfo(
            id = "earth",
            name = "Earth",
            colorHex = 0xFF2B82C5,
            radiusKm = 6371.0,
            massKg = 5.9722e24,
            gravityMS2 = 9.807,
            orbitalPeriodDays = 365.256,
            rotationPeriodHours = 23.934,
            numMoons = 1,
            hasRings = false,
            orbitalElements = OrbitalElements(
                a0 = 1.00000011, aRate = 0.00000005,
                e0 = 0.01671022, eRate = -0.00003804,
                i0 = 0.00005, iRate = -0.012946,
                L0 = 100.46435, LRate = 35999.37245,
                w0 = 102.94719, wRate = 0.323272,
                node0 = -11.26064, nodeRate = -0.241077
            ),
            description = "Our home planet, the only known place in the universe inhabited by living things."
        ),
        PlanetInfo(
            id = "mars",
            name = "Mars",
            colorHex = 0xFFD14C32,
            radiusKm = 3389.5,
            massKg = 6.4171e23,
            gravityMS2 = 3.721,
            orbitalPeriodDays = 686.98,
            rotationPeriodHours = 24.623,
            numMoons = 2,
            hasRings = false,
            orbitalElements = OrbitalElements(
                a0 = 1.52366231, aRate = -0.00000072,
                e0 = 0.09341233, eRate = 0.00011902,
                i0 = 1.85061, iRate = -0.000475,
                L0 = -4.55343, LRate = 19140.30268,
                w0 = 336.04084, wRate = 0.444410,
                node0 = 49.57854, nodeRate = -0.268527
            ),
            description = "The Red Planet, a dusty, cold, desert world with a very thin atmosphere."
        ),
        PlanetInfo(
            id = "jupiter",
            name = "Jupiter",
            colorHex = 0xFFC88B3A,
            radiusKm = 69911.0,
            massKg = 1.8982e27,
            gravityMS2 = 24.79,
            orbitalPeriodDays = 4332.59,
            rotationPeriodHours = 9.925,
            numMoons = 95,
            hasRings = true,
            orbitalElements = OrbitalElements(
                a0 = 5.20336301, aRate = 0.00060737,
                e0 = 0.04839266, eRate = -0.00012880,
                i0 = 1.30530, iRate = -0.004157,
                L0 = 34.40438, LRate = 3034.74612,
                w0 = 14.75385, wRate = 0.212526,
                node0 = 100.55615, nodeRate = 0.274043
            ),
            description = "More than twice as massive as all the other planets combined."
        ),
        PlanetInfo(
            id = "saturn",
            name = "Saturn",
            colorHex = 0xFFE2BF7D,
            radiusKm = 58232.0,
            massKg = 5.6834e26,
            gravityMS2 = 10.44,
            orbitalPeriodDays = 10759.22,
            rotationPeriodHours = 10.656,
            numMoons = 146,
            hasRings = true,
            orbitalElements = OrbitalElements(
                a0 = 9.53707032, aRate = -0.00301530,
                e0 = 0.05415060, eRate = -0.00036762,
                i0 = 2.48446, iRate = 0.006934,
                L0 = 49.94432, LRate = 1222.49362,
                w0 = 92.43194, wRate = -0.418972,
                node0 = 113.66550, nodeRate = -0.288671
            ),
            description = "Adorned with a dazzling, complex system of icy rings."
        ),
        PlanetInfo(
            id = "uranus",
            name = "Uranus",
            colorHex = 0xFF4B70DD,
            radiusKm = 25362.0,
            massKg = 8.6810e25,
            gravityMS2 = 8.69,
            orbitalPeriodDays = 30685.4,
            rotationPeriodHours = -17.24,
            numMoons = 28,
            hasRings = true,
            orbitalElements = OrbitalElements(
                a0 = 19.19126393, aRate = 0.00152025,
                e0 = 0.04716771, eRate = -0.00019150,
                i0 = 0.76986, iRate = -0.002701,
                L0 = 313.23218, LRate = 428.48203,
                w0 = 170.96424, wRate = 0.408052,
                node0 = 74.00595, nodeRate = 0.042405
            ),
            description = "An ice giant planet with an extreme axial tilt of 98 degrees."
        ),
        PlanetInfo(
            id = "neptune",
            name = "Neptune",
            colorHex = 0xFF274687,
            radiusKm = 24622.0,
            massKg = 1.02413e26,
            gravityMS2 = 11.15,
            orbitalPeriodDays = 60189.0,
            rotationPeriodHours = 16.11,
            numMoons = 16,
            hasRings = true,
            orbitalElements = OrbitalElements(
                a0 = 30.06896348, aRate = -0.00125196,
                e0 = 0.00858587, eRate = 0.00002514,
                i0 = 1.76917, iRate = -0.000035,
                L0 = -55.12003, LRate = 218.45945,
                w0 = 44.96476, wRate = -0.322414,
                node0 = 131.78060, nodeRate = -0.005086
            ),
            description = "Dark, cold, and whipped by supersonic winds, Neptune is the most distant major planet."
        ),
        PlanetInfo(
            id = "pluto",
            name = "Pluto",
            colorHex = 0xFFB4A596,
            radiusKm = 1188.3,
            massKg = 1.303e22,
            gravityMS2 = 0.62,
            orbitalPeriodDays = 90560.0,
            rotationPeriodHours = -153.29,
            numMoons = 5,
            hasRings = false,
            orbitalElements = OrbitalElements(
                a0 = 39.48168677, aRate = -0.00076912,
                e0 = 0.24880766, eRate = 0.00006465,
                i0 = 17.14175, iRate = 0.003075,
                L0 = 238.92881, LRate = 145.20780,
                w0 = 224.06676, wRate = -0.040629,
                node0 = 110.30347, nodeRate = -0.011834
            ),
            description = "Dwarf planet in the Kuiper belt with a heart-shaped glacier named Tombaugh Regio."
        )
    )
}
