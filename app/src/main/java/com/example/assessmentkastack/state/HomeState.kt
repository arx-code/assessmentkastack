package com.example.assessmentkastack.state

enum class AuraMode { IDLE, LISTENING }

data class HomeState(
    val auraMode: AuraMode = AuraMode.IDLE,
    val audioAmplitude: Float = 0f,
    val isKeyboardVisible: Boolean = false
)