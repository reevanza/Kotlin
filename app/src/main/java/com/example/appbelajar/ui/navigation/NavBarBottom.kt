package com.example.appbelajar.ui.navigation

import androidx.compose.material.icons.Icons
import com.example.appbelajar.R
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.appbelajar.core.AppRoutes

@Composable
fun BottomNavBar(navController: NavController, pages: Int = 0) {
    val menuItems = listOf(
        Triple(AppRoutes.HomeScreen, Icons.Filled.Home, Icons.Outlined.Home) to "Beranda",
        Triple(AppRoutes.Jadwal, Icons.Filled.DateRange, Icons.Outlined.DateRange) to "Jadwal",
        Triple(AppRoutes.Stats, R.drawable.stat_filled, R.drawable.stat_outlined) to "Statistik",
        Triple(AppRoutes.Settings, Icons.Filled.Settings, Icons.Outlined.Settings) to "Pengaturan",

    )
    NavigationBar(
        containerColor = Color.White
    ) {
        menuItems.forEachIndexed { index, item ->
            val (routeIcons, label) = item
            val (route, filledIcon, outlineIcon) = routeIcons
            val selected = pages == index

            NavigationBarItem(
                icon = {
                    if (filledIcon is ImageVector) {
                        Icon(
                            imageVector = if (selected) filledIcon else outlineIcon as ImageVector,
                            contentDescription = "icon"
                        )
                    } else {
                        Icon(
                            painter = painterResource(id = if (selected) filledIcon as Int else outlineIcon as Int),
                            contentDescription = "icon"
                        )
                    }
                }
                ,
                colors = NavigationBarItemColors(
                    selectedIconColor = Color(0xFF7C2D12),
                    selectedTextColor = Color(0xFF7C2D12),
                    selectedIndicatorColor = Color.Unspecified,
                    unselectedIconColor = Color(0xFF7C2D12),
                    unselectedTextColor = Color(0xFF7C2D12),
                    disabledIconColor = Color.Unspecified,
                    disabledTextColor = Color.Unspecified,
                ),
                label = { Text(label) },
                selected = pages == index,
                onClick = {
                    navController.navigate(route.routes) {
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}