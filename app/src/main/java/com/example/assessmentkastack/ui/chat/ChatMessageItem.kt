package com.example.assessmentkastack.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assessmentkastack.state.PipelineState
import com.example.assessmentkastack.ui.home.AccentPeach
import com.example.assessmentkastack.ui.home.SurfaceDark
import com.example.assessmentkastack.ui.home.TextMuted

@Composable
fun ChatMessageItem(
    sender: String,
    message: String,
    timestamp: String
) {
    val isUser = sender.equals("User", ignoreCase = true) || sender.equals("Commander", ignoreCase = true)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        // Header line: time and sender
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
        ) {
            Text(
                text = timestamp,
                fontSize = 12.sp,
                color = TextMuted
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = sender,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Message Bubble
        Box(
            modifier = Modifier
                .widthIn(max = 300.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceDark)
                .padding(14.dp)
        ) {
            Text(
                text = message,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.9f),
                lineHeight = 20.sp
            )
        }
    }
}

// State Driven UI Indicator for Pipeline
@Composable
fun PipelineStatusCard(state: PipelineState) {
    if (state is PipelineState.Idle) return

    val label = when (state) {
        PipelineState.Typing -> "TYPING..."
        PipelineState.Validating -> "VALIDATING COMMAND..."
        PipelineState.Processing -> "PROCESSING DATA"
        PipelineState.Responding -> "GENERATING RESPONSE..."
        is PipelineState.Error -> "ERROR: ${state.message}"
        else -> return
    }

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Aura",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = AccentPeach
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Just now",
                fontSize = 12.sp,
                color = TextMuted
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .widthIn(min = 180.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceDark)
                .padding(14.dp)
        ) {
            Column {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentPeach,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .height(2.dp),
                    color = AccentPeach,
                    trackColor = SurfaceDark
                )
            }
        }
    }
}