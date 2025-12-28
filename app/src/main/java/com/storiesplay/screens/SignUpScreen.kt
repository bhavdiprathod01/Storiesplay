package com.storiesplay.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.storiesplay.R

@Composable
fun SignUpScreen(navController: NavController? = null) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rePassword by remember { mutableStateOf("") }

    val poppins = FontFamily(Font(R.font.lato_bold))
    val poppins_reg = FontFamily(Font(R.font.lato_regular))

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_app),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.splashlogo),
                contentDescription = "App Logo",
                modifier = Modifier.height(300.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))
            Text("Hi,", fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = poppins, color = Color(0xFF00A896))
            Text("Welcome", fontSize = 22.sp, fontWeight = FontWeight.Bold, fontFamily = poppins, color = Color(0xFF00A896))

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = username, onValueChange = { username = it },
                placeholder = { Text("User name", fontFamily = poppins_reg, color = Color.Gray) },
                modifier = Modifier.fillMaxWidth(). height(50.dp).background(Color.White, RoundedCornerShape(30)),
                shape = RoundedCornerShape(5), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Transparent, unfocusedBorderColor = Color.Transparent)
            )

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = email, onValueChange = { email = it },
                placeholder = { Text("Email", fontFamily = poppins_reg, color = Color.Gray) },
                modifier = Modifier.fillMaxWidth(). height(50.dp).background(Color.White, RoundedCornerShape(30)),
                shape = RoundedCornerShape(5), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Transparent, unfocusedBorderColor = Color.Transparent)
            )

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = password, onValueChange = { password = it },
                placeholder = { Text("Password", fontFamily = poppins_reg, color = Color.Gray) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(). height(50.dp).background(Color.White, RoundedCornerShape(30)),
                shape = RoundedCornerShape(5), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Transparent, unfocusedBorderColor = Color.Transparent)
            )

            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = rePassword, onValueChange = { rePassword = it },
                placeholder = { Text("Re-Password", fontFamily = poppins_reg, color = Color.Gray) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(). height(50.dp).background(Color.White, RoundedCornerShape(30)),
                shape = RoundedCornerShape(5), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Transparent, unfocusedBorderColor = Color.Transparent)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* handle signup */ },
                modifier = Modifier.fillMaxWidth().height(55.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A896))
            ) {
                Text("SIGN UP", color = Color.White, fontSize = 17.sp, fontFamily = poppins, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            ClickableText(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White, fontFamily = poppins, fontSize = 15.sp)) {
                        append("Already have account? ")
                    }
                    withStyle(SpanStyle(color = Color(0xFF00A896), fontFamily = poppins, fontWeight = FontWeight.Bold)) {
                        append("Sign in")
                    }
                },
                onClick = { navController?.navigate("login") },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}