package com.example.assessmentkastack

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

sealed interface AuraState {
    data object Idle : AuraState
    data class Listening(val amplitude: Float) : AuraState
}

@Composable
fun AuraCircle(
    state: AuraState,
    modifier: Modifier = Modifier,
    baseColor: Color = Color(0xFF00E5FF),
    size: Dp = 200.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "AuraIdlePulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "PulseRadius"
    )

    val currentIntensity = when (state) {
        is AuraState.Idle -> pulseRadius
        is AuraState.Listening -> 1.0f + (state.amplitude.coerceIn(0f, 1f) * 0.6f)
    }

    Canvas(modifier = modifier.size(size)) {
        val centerOffset = Offset(size.toPx() / 2f, size.toPx() / 2f)
        val baseRadius = (size.toPx() / 2f) * 0.5f

        // Outer glow layer
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(baseColor.copy(alpha = 0.4f * currentIntensity), Color.Transparent),
                center = centerOffset,
                radius = baseRadius * 1.8f * currentIntensity
            ),
            radius = baseRadius * 1.8f * currentIntensity,
            center = centerOffset
        )

        // Mid glow layer
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(baseColor.copy(alpha = 0.7f * currentIntensity), Color.Transparent),
                center = centerOffset,
                radius = baseRadius * 1.3f * currentIntensity
            ),
            radius = baseRadius * 1.3f * currentIntensity,
            center = centerOffset
        )

        // Core solid circle
        drawCircle(
            color = baseColor,
            radius = baseRadius * currentIntensity * 0.9f,
            center = centerOffset
        )
    }
}


