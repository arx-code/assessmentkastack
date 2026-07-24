//package com.example.assessmentkastack.state
//
//sealed class PipelineState {
//    object Idle : PipelineState()
//    data class Typing(val text: String) : PipelineState()
//    object Validating : PipelineState()
//    object Processing : PipelineState()
//    data class Responding(val chunk: String) : PipelineState()
//    data class Error(val message: String, val lastFailedMessage: String) : PipelineState()
//}