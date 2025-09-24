package com.example.appbelajar.ui.navigation

import android.content.Context
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.appbelajar.core.AppRoutes
import com.example.appbelajar.ui.screens.Jadwal
import com.example.appbelajar.ui.screens.Home
import com.example.appbelajar.ui.screens.Login
import com.example.appbelajar.ui.screens.Register
import com.example.appbelajar.ui.screens.Settings
import com.example.appbelajar.ui.screens.Stats

@Composable
fun Navigation (navController: NavHostController){
//    val context = LocalContext.current
    NavHost(
        navController = navController,
        startDestination = AppRoutes.Login.routes
    ){
        composable(
            AppRoutes.Login.routes
        ){
            Login(navController)
        }
        composable(
            AppRoutes.Register.routes
        ){
            Register(navController)
        }
        composable(
            AppRoutes.HomeScreen.routes
        ){
            Home(navController)
        }
        composable(
            AppRoutes.Settings.routes
        ){
            Settings(navController)
        }
        composable(
            AppRoutes.Jadwal.routes
        ){
            Jadwal(navController)
        }
        composable(
            AppRoutes.Stats.routes
        ){
            Stats(navController)
        }
    }
}
