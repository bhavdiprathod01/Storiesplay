package com.storiesplay.screens.home.navigtion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storiesplay.R
import com.storiesplay.latoBold

@Composable
fun Header() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "STORIES",
            color = Color.White,
            fontSize = 26.sp,
            fontFamily = latoBold,
            fontWeight = FontWeight.Bold

        )
        IconButton(onClick = {}) {
            Icon(
                painter = painterResource(id = R.drawable.baseline_workspace_),
                contentDescription = null,
                tint = Color(0xFFFFD700)
            )
        }
    }
}
