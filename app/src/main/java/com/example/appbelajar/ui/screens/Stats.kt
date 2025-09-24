package com.example.appbelajar.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.appbelajar.ui.navigation.BottomNavBar

@Composable
fun Stats(navController: NavController) {
    val brown = Color(0xFF7C2D12)
    val brownLight = Color(0xFFD7CCC8)

    Scaffold(
        bottomBar = { BottomNavBar(navController = navController, pages = 2) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(listOf(brown.copy(alpha = 0.05f), Color.White))
                )
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Statistik Belajar",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = brown
                )
            )
            Spacer(modifier = Modifier.height(24.dp))

            StatsCard("Waktu Belajar Minggu Ini", "12 jam 45 menit", 12f / 20f, brown, brownLight)
            StatsCard("Tugas Selesai", "18 / 25 Tugas", 18f / 25f, brown, brownLight)
            StatsCard("Rata-rata Fokus per Sesi", "28 menit", 28f / 60f, brown, brownLight)
        }
    }
}

@Composable
fun StatsCard(title: String, value: String, progress: Float, brown: Color, bgColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = brown)
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, color = brown)
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth(),
            color = brown,
            trackColor = Color.White.copy(alpha = 0.3f),
            strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StatsPreview() {
    Stats(navController = rememberNavController())
}
