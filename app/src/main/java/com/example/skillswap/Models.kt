package com.example.skill
data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val skillsOffered: List<String> = emptyList(),
    val skillsWanted: List<String> = emptyList()
)
