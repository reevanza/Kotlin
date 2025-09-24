package com.example.appbelajar.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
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
fun Jadwal (navController: NavController) {
    val brown = Color(0xFF7C2D12)
    val brownLight = Color(0xFFD7CCC8)

    Scaffold(
        bottomBar = { BottomNavBar(navController = navController, pages = 1) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(brown.copy(alpha = 0.05f), Color.White)
                    )
                )
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Jadwal Aktivitas",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = brown
                )
            )
            Spacer(modifier = Modifier.height(24.dp))

            JadwalCard(
                title = "Senin",
                jadwal = listOf(
                    "08.00 – Belajar Kotlin",
                    "09.30 – Diskusi UI/UX",
                    "13.00 – Latihan Algoritma",
                    "15.30 – Review Proyek"
                ),
                bgColor = brownLight
            )
            JadwalCard(
                title = "Selasa",
                jadwal = listOf(
                    "08.00 – Membuat Aplikasi Compose",
                    "09.00 – Presentasi Materi",
                    "10.30 – Debugging Project",
                    "14.00 – Latihan Desain UI",
                    "16.00 – Evaluasi Progress"
                ),
                bgColor = brownLight
            )
            JadwalCard(
                title = "Rabu",
                jadwal = listOf(
                    "07.30 – Riset Teknologi",
                    "09.00 – Baca Dokumentasi",
                    "11.00 – Coding Session",
                    "13.30 – Testing Fitur Baru",
                    "15.00 – Update Trello",
                    "16.30 – Refactor Kode"
                ),
                bgColor = brownLight
            )
            JadwalCard(
                title = "Kamis",
                jadwal = listOf(
                    "08.00 – Belajar API",
                    "09.30 – Integrasi Backend",
                    "11.00 – Testing API",
                    "13.00 – Workshop UI",
                    "14.30 – Pair Programming",
                    "16.00 – Review Progress Mingguan"
                ),
                bgColor = brownLight
            )
            JadwalCard(
                title = "Jumat",
                jadwal = listOf(
                    "08.00 – Standup Meeting",
                    "09.00 – Implementasi Feedback",
                    "10.30 – Optimalisasi Kode",
                    "13.00 – Latihan Presentasi",
                    "15.00 – Retrospective Mingguan",
                    "16.00 – Dokumentasi Proyek"
                ),
                bgColor = brownLight
            )
        }
    }
}

@Composable
fun JadwalCard(title: String, jadwal: List<String>, bgColor: Color) {
    val brown = Color(0xFF7C2D12)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = brown
            )
            Spacer(modifier = Modifier.height(8.dp))
            jadwal.forEachIndexed { index, item ->
                Text(text = item, color = brown)
                if (index != jadwal.lastIndex)
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun JadwalPreview() {
    Jadwal(navController = rememberNavController())
}
