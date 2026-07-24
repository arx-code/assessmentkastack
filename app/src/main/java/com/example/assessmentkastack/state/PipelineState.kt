package com.example.assessmentkastack.state

sealed interface PipelineState {
    data object Idle : PipelineState
    data object Recording : PipelineState
    data object Processing : PipelineState
    data object Typing : PipelineState
    data object Validating : PipelineState
    data object Responding : PipelineState
    data class Success<out T>(val data: T) : PipelineState
    data class Error(val message: String) : PipelineState
}