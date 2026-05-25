package com.example.crud_data

data class AkunResponse(
    val status: String,
    val message: String,
    val data: UserData? = null
)

data class UserData(
    val id: Int,
    val username: String,
    val email: String
)