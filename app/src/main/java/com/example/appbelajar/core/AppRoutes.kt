package com.example.appbelajar.core

sealed class AppRoutes (val routes: String) {
    object Login: AppRoutes("login")
    object Register: AppRoutes("register")
    object HomeScreen: AppRoutes("home")
    object Settings : AppRoutes("setting")
    object Jadwal : AppRoutes("jadwal")
    object Stats : AppRoutes("stats")
}