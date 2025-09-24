package com.example.appbelajar.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
fun Settings(navController: NavController) {
    val brown = Color(0xFF7C2D12)
    val brownLight = Color(0xFFD7CCC8)

    Scaffold(
        bottomBar = { BottomNavBar(navController = navController, pages = 3) }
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
                text = "Pengaturan",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = brown
                )
            )
            Spacer(modifier = Modifier.height(24.dp))

            SettingsCard("Notifikasi", "Aktifkan notifikasi harian", brown, brownLight)
            SettingsCard("Tema", "Pilih tema terang / gelap", brown, brownLight)
            SettingsCard("Bahasa", "Ubah bahasa aplikasi", brown, brownLight)
            SettingsCard("Privasi", "Kelola data dan izin aplikasi", brown, brownLight)
            SettingsCard("Tentang Aplikasi", "Versi 1.0.0", brown, brownLight)
        }
    }
}

@Composable
fun SettingsCard(title: String, subtitle: String, brown: Color, bgColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = brown)
            Spacer(modifier = Modifier.height(4.dp))
            Text(subtitle, color = brown)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsPreview() {
    Settings(navController = rememberNavController())
}
