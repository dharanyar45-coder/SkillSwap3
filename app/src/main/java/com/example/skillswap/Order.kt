package com.example.skillswap

data class Offer(
    val postId: String = "",
    val fromUserId: String = "",
    val fromUserName: String = "",
    val toUserId: String = "",
    val toUserName: String = "",
    val fromSkill: String = "",
    val toSkill: String = "",
    val status: String = "",
    val createdAt: Long = 0
)