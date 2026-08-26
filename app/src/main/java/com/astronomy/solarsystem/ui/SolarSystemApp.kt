package com.astronomy.solarsystem.ui

import android.opengl.GLSurfaceView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.astronomy.solarsystem.data.PlanetRepository
import com.astronomy.solarsystem.data.StarRepository
import com.astronomy.solarsystem.render.DistanceScaleMode
import com.astronomy.solarsystem.render.PlanetScaleMode
import com.astronomy.solarsystem.render.SolarSystemRenderer
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolarSystemApp(viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val tabs = listOf("3D View", "Dashboard", "Sky Map", "Physics", "Light Time", "Settings")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Solar System Explorer", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0B0E14)),
                actions = {
                    Text(
                        text = "● EPHEMERIS ACTIVE",
                        color = Color(0xFF00FF66),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF0B0E14)) {
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = uiState.activeTab == index,
                        onClick = { viewModel.setActiveTab(index) },
                        label = { Text(title, color = if (uiState.activeTab == index) Color(0xFF4CA6FF) else Color.Gray) },
                        icon = {
                            val icon = when (index) {
                                0 -> Icons.Default.Public
                                1 -> Icons.Default.Dashboard
                                2 -> Icons.Default.Explore
                                3 -> Icons.Default.Functions
                                4 -> Icons.Default.Timer
                                else -> Icons.Default.Settings
                            }
                            Icon(icon, contentDescription = title, tint = if (uiState.activeTab == index) Color(0xFF4CA6FF) else Color.Gray)
                        }
                    )
                }
            }
        },
        containerColor = Color(0xFF05070B)
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            when (uiState.activeTab) {
                0 -> View3DScreen(viewModel)
                1 -> DashboardScreen(uiState, viewModel)
                2 -> SkyMapScreen()
                3 -> PhysicsScreen(uiState)
                4 -> LightTimeScreen()
                5 -> SettingsScreen(uiState, viewModel)
            }
        }
    }
}

@Composable
fun View3DScreen(viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd HH:mm:ss 'UTC'", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") } }

    Box(modifier = Modifier.fillMaxSize()) {
        // OpenGL 3D Surface
        AndroidView(
            factory = { context ->
                GLSurfaceView(context).apply {
                    setEGLContextClientVersion(2)
                    setRenderer(SolarSystemRenderer(viewModel.sceneState))
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        // Time Simulation Controls Overlay
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color(0xCC0B0E14))
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = dateFormat.format(Date(uiState.currentEpochMillis)),
                color = Color.White,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { viewModel.setSpeedMultiplier(-1000.0) }) {
                    Icon(Icons.Default.FastRewind, contentDescription = "Reverse", tint = Color.White)
                }
                IconButton(onClick = { viewModel.togglePause() }) {
                    Icon(
                        if (uiState.isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                        contentDescription = "Play/Pause",
                        tint = Color.White
                    )
                }
                IconButton(onClick = { viewModel.setSpeedMultiplier(1.0) }) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "1x Speed", tint = Color.White)
                }
                IconButton(onClick = { viewModel.setSpeedMultiplier(10000.0) }) {
                    Icon(Icons.Default.FastForward, contentDescription = "Fast Forward", tint = Color.White)
                }
                Button(onClick = { viewModel.resetToNow() }) {
                    Text("NOW")
                }
            }
        }
    }
}

@Composable
fun DashboardScreen(uiState: UiState, viewModel: MainViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Planetary Scientific Dashboard", color = Color.White, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(12.dp))

        // Planet Selection Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(PlanetRepository.PLANETS) { planet ->
                FilterChip(
                    selected = uiState.selectedPlanet.id == planet.id,
                    onClick = { viewModel.selectPlanet(planet) },
                    label = { Text(planet.name) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        val planet = uiState.selectedPlanet
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF131822)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(planet.name, color = Color(0xFF4CA6FF), fontSize = 24.sp)
                Text(planet.description, color = Color.LightGray, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Divider(color = Color.DarkGray)
                Spacer(modifier = Modifier.height(12.dp))

                Text("● STATIC NASA DATA", color = Color.Gray, fontSize = 11.sp)
                Text("Radius: ${planet.radiusKm} km", color = Color.White)
                Text("Mass: ${planet.massKg} kg", color = Color.White)
                Text("Surface Gravity: ${planet.gravityMS2} m/s²", color = Color.White)
                Text("Orbital Period: ${planet.orbitalPeriodDays} days", color = Color.White)
                Text("Known Moons: ${planet.numMoons}", color = Color.White)

                if (planet.id == "earth" && uiState.moonState != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("● LIVE CALCULATED MOON DATA", color = Color(0xFF00FF66), fontSize = 11.sp)
                    Text("Phase: ${uiState.moonState.phaseName}", color = Color.White)
                    Text("Illumination: ${(uiState.moonState.illuminatedFraction * 100).toInt()}%", color = Color.White)
                    Text("Distance to Earth: ${uiState.moonState.distanceKm.toInt()} km", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun SkyMapScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Interactive Sky Map (Canvas)", color = Color.White, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Projection of bright stars & equatorial celestial grid", color = Color.Gray, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Canvas(modifier = Modifier.fillMaxSize().background(Color(0xFF020305))) {
            val center = Offset(size.width / 2, size.height / 2)
            val scale = size.width / 360.0f

            // Draw celestial grid
            for (ra in 0..360 step 30) {
                drawLine(
                    color = Color(0xFF1E2838),
                    start = Offset(ra * scale, 0f),
                    end = Offset(ra * scale, size.height),
                    strokeWidth = 1f
                )
            }

            // Draw Stars
            StarRepository.BRIGHT_STARS.forEach { star ->
                val x = (star.raDeg * scale).toFloat()
                val y = center.y - (star.decDeg * scale).toFloat()
                val radius = (4.0 - star.mag).coerceAtLeast(1.5).toFloat()

                drawCircle(
                    color = Color.White,
                    radius = radius,
                    center = Offset(x, y)
                )
            }
        }
    }
}

@Composable
fun PhysicsScreen(uiState: UiState) {
    var weightKg by remember { mutableStateOf("70") }
    val currentWeight = weightKg.toDoubleOrNull() ?: 70.0

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Physics & Gravity Calculator", color = Color.White, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = weightKg,
            onValueChange = { weightKg = it },
            label = { Text("Your Mass on Earth (kg)") },
            colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(PlanetRepository.PLANETS) { planet ->
                val weightOnPlanet = currentWeight * (planet.gravityMS2 / 9.807)
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF131822))) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(planet.name, color = Color.White)
                        Text("${String.format("%.1f", weightOnPlanet)} kg (${planet.gravityMS2} m/s²)", color = Color(0xFF4CA6FF))
                    }
                }
            }
        }
    }
}

@Composable
fun LightTimeScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Light-Travel Time Table", color = Color.White, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Time required for light/radio signals from Sun to planet", color = Color.Gray, fontSize = 12.sp)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(PlanetRepository.PLANETS) { planet ->
                val distAu = planet.orbitalElements.a0
                val lightSeconds = distAu * 149597870.7 / 299792.458
                val mins = (lightSeconds / 60).toInt()
                val secs = (lightSeconds % 60).toInt()

                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF131822))) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(planet.name, color = Color.White)
                        Text("${mins}m ${secs}s (${String.format("%.2f", distAu)} AU)", color = Color(0xFF00FF66))
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(uiState: UiState, viewModel: MainViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Scale & Visualization Settings", color = Color.White, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Text("Planet Scale Mode", color = Color.LightGray)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PlanetScaleMode.values().forEach { mode ->
                FilterChip(
                    selected = uiState.planetScaleMode == mode,
                    onClick = { viewModel.setPlanetScaleMode(mode) },
                    label = { Text(mode.name) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Distance Scale Mode", color = Color.LightGray)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DistanceScaleMode.values().forEach { mode ->
                FilterChip(
                    selected = uiState.distanceScaleMode == mode,
                    onClick = { viewModel.setDistanceScaleMode(mode) },
                    label = { Text(mode.name) }
                )
            }
        }
    }
}
