package com.example.assessmentkastack.state

import com.example.assessmentkastack.model.ChatMessage

data class ChatState(
    val messages: List<ChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)