package com.example.assessmentkastack.ui.home

import android.graphics.BlurMaskFilter
import androidx.camera.video.Recording
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PaintingStyle
import androidx.compose.ui.graphics.SweepGradientShader
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.assessmentkastack.state.PipelineState

// Original neon glow colors from the screenshot
private val CyanGlow = Color(0xFF00E5FF)
private val BlueGlow = Color(0xFF2979FF)
private val PurpleGlow = Color(0xFF9D00FF)
private val MagentaGlow = Color(0xFFE040FB)

@Composable
fun AuraCircle(
    state: PipelineState,
    amplitude: Float = 0f, // Microphone amplitude normalised between 0.0f and 1.0f
    modifier: Modifier = Modifier,
    size: Dp = 260.dp
) {
    // 1. Idle Breathing Animation setup
    val infiniteTransition = rememberInfiniteTransition(label = "AuraBreathing")

    val breathingPulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "BreathingPulse"
    )

    val breathingRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 10000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "BreathingRotation"
    )

    // 2. Smoothly react to real-time mic amplitude when listening
    val animatedAmplitude by animateFloatAsState(
        targetValue = if (state is PipelineState.Recording) amplitude.coerceIn(0f, 1f) else 0f,
        animationSpec = tween(durationMillis = 100),
        label = "AmplitudeGlow"
    )

    // Dynamic scale and glow radius based on state
    val currentScale = if (state is PipelineState.Recording) {
        1.0f + (animatedAmplitude * 0.25f)
    } else {
        breathingPulse
    }

    val blurRadius = if (state is PipelineState.Recording) {
        45f + (animatedAmplitude * 55f)
    } else {
        35f
    }

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = this.center
            val baseRadius = (size.toPx() / 2) * 0.65f * currentScale

            drawIntoCanvas { canvas ->
                val nativeCanvas = canvas.nativeCanvas

                // Define sweep gradient shader matching screenshot colors
                val colors = listOf(CyanGlow, BlueGlow, PurpleGlow, MagentaGlow, CyanGlow)
                val shader = SweepGradientShader(
                    center = center,
                    colors = colors
                )

                // Outer Soft Aura Glow (Blur Layer)
                val glowPaint = Paint().asFrameworkPaint().apply {
                    isAntiAlias = true
                    style = android.graphics.Paint.Style.STROKE
                    strokeWidth = 18f + (animatedAmplitude * 12f)
                    this.shader = shader
                    maskFilter = BlurMaskFilter(blurRadius, BlurMaskFilter.Blur.NORMAL)
                }

                // Inner Crisp Rings Paint
                val ringPaint = Paint().asFrameworkPaint().apply {
                    isAntiAlias = true
                    style = android.graphics.Paint.Style.STROKE
                    strokeWidth = 4f
                    this.shader = shader
                }

                nativeCanvas.save()
                nativeCanvas.rotate(breathingRotation, center.x, center.y)

                // 1. Draw Outer Glowing Background Blur
                nativeCanvas.drawCircle(center.x, center.y, baseRadius, glowPaint)

                // 2. Draw Main Concentric Inner & Outer Neon Rings
                nativeCanvas.drawCircle(center.x, center.y, baseRadius - 4f, ringPaint)
                nativeCanvas.drawCircle(center.x, center.y, baseRadius + 4f, ringPaint)

                nativeCanvas.restore()
            }
        }
    }
}