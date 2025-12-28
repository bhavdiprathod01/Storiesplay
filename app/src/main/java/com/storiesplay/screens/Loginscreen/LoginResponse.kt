package com.storiesplay.screens.Loginscreen
data class LoginResponse(
    val user: User,
    val token: String,
    val message: String
)

data class User(
    val id: Int,
    val first_name: String,
    val last_name: String,
    val email: String,
    val avatar: String?,
    val role: Role
)

data class Role(
    val id: Int,
    val name: String,
    val type: String
)
