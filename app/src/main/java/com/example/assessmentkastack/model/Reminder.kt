package com.example.assessmentkastack.model

import java.util.UUID

data class Reminder(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val scheduledTime: Long
)