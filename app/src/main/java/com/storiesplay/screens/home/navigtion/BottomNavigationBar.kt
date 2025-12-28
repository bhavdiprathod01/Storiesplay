package com.storiesplay.screens.home.navigtion

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.storiesplay.R
import com.storiesplay.latoRegular
import com.storiesplay.screens.home.navigtion.BottomNavItem

@Composable
fun BottomNavigationBar(navController: NavController) {

    val items = listOf(
        BottomNavItem("Home", R.drawable.home_icon, "home"),
        BottomNavItem("Search", R.drawable.search, "search"),
        BottomNavItem("News & Hot", R.drawable.photo_album, "news"),
        BottomNavItem("Downloads", R.drawable.baseline_download, "downloads"),
        BottomNavItem("Profile", R.drawable.baseline_person, "profile")
    )

    NavigationBar(containerColor = Color(0xFF101B27)) {

        val navBackStackEntry = navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry.value?.destination?.route

        items.forEach { item ->

            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo("home") { inclusive = false }
                        launchSingleTop = true
                    }
                },

                icon = {
                    Icon(
                        painter = painterResource(id = item.icon),
                        contentDescription = item.title,
                        tint = if (currentRoute == item.route)
                            Color(0xFF00A896)
                        else Color.White
                    )
                },

                label = {
                    Text(
                        text = item.title,
                        fontFamily = latoRegular,
                        color = if (currentRoute == item.route)
                            Color(0xFF00A896)
                        else Color.White,
                        fontSize = 10.sp
                    )
                }
            )
        }
    }
}
