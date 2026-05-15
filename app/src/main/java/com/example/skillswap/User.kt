package com.example.skillswap

data class User(
    val userId: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val skills: List<String> = emptyList(),
    val tStaterustScore: Int = 100
)