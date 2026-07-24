package com.example.assessmentkastack.model

data class UserProfile(
    val name: String = "",
    val age: Int = 0,
    val phone: String = "",
    val traits: List<String> = emptyList()
)