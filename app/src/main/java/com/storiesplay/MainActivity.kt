package com.storiesplay

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.storiesplay.navigation.AppNavGraph
import com.storiesplay.screens.ForgotPasswordScreen
import com.storiesplay.screens.Loginscreen.LoginScreen
import com.storiesplay.screens.SignUpScreen
import com.storiesplay.ui.theme.StoriesplayTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            StoriesplayTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AppNavGraph(navController)
                }
            }
        }
    }
}




val latoBold = FontFamily(Font(R.font.lato_bold))
val latoRegular = FontFamily(Font(R.font.lato_regular))


// ✅ PREVIEWS
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLoginScreen() {
    val navController = rememberNavController() // fake controller for preview
    StoriesplayTheme {
        LoginScreen(navController)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewSignUpScreen() {
    val navController = rememberNavController()
    StoriesplayTheme {
        SignUpScreen(navController)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewForgotPasswordScreen() {
    val navController = rememberNavController()
    StoriesplayTheme {
        ForgotPasswordScreen(navController)
    }
}