package com.storiesplay.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.storiesplay.screens.home.navigtion.BottomNavigationBar
import com.storiesplay.screens.home.navigtion.Header
import com.storiesplay.screens.home.navigtion.HomeSection

@Composable
fun HomeScreen(navController: NavController) {

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) },
        containerColor = Color(0xFF0B1622)
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            Header()
            HomeSection("Continue watching")
            HomeSection("Love Stories")
            HomeSection("Horror Stories")

            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}
