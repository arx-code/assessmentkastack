package com.example.assessmentkastack.model

data class MessageMeta(
    val modelVersion: String = "aura-v1",
    val tokensUsed: Int = 0,
    val isFlagged: Boolean = false
)