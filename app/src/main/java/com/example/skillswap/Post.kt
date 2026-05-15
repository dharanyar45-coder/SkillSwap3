package com.example.skillswap

data class Post(
    val userId: String = "",
    val userName: String = "",
    val skillCategory: String = "",
    val description: String = "",
    val pointsRequired: Int = 0,
    val status: String = "",
    val createdAt: Long = 0
)