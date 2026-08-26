package com.astronomy.solarsystem.data

data class Star(
    val name: String,
    val raDeg: Double,
    val decDeg: Double,
    val mag: Double,
    val constellation: String
)

object StarRepository {
    val BRIGHT_STARS = listOf(
        Star("Sirius", 101.287, -16.716, -1.46, "Canis Major"),
        Star("Canopus", 95.988, -52.696, -0.74, "Carina"),
        Star("Rigil Kentaurus", 219.901, -60.834, -0.27, "Centaurus"),
        Star("Arcturus", 213.915, 19.182, -0.05, "Boötes"),
        Star("Vega", 279.234, 38.784, 0.03, "Lyra"),
        Star("Capella", 79.172, 45.998, 0.08, "Auriga"),
        Star("Rigel", 78.634, -8.202, 0.13, "Orion"),
        Star("Procyon", 114.825, 5.225, 0.34, "Canis Minor"),
        Star("Betelgeuse", 88.793, 7.407, 0.50, "Orion"),
        Star("Achernar", 24.429, -57.237, 0.46, "Eridanus"),
        Star("Hadar", 210.956, -60.373, 0.61, "Centaurus"),
        Star("Altair", 297.696, 8.868, 0.76, "Aquila"),
        Star("Aldebaran", 68.980, 16.509, 0.85, "Taurus"),
        Star("Antares", 247.352, -26.432, 0.96, "Scorpius"),
        Star("Spica", 201.298, -11.161, 0.98, "Virgo"),
        Star("Pollux", 116.329, 28.026, 1.14, "Gemini"),
        Star("Fomalhaut", 344.413, -29.622, 1.16, "Piscis Austrinus"),
        Star("Deneb", 310.358, 45.280, 1.25, "Cygnus"),
        Star("Regulus", 152.093, 11.967, 1.36, "Leo")
    )
}
