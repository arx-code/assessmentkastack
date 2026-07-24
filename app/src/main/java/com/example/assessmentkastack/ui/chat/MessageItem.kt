package com.example.assessmentkastack.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.assessmentkastack.data.database.entity.ChatMessageEntity
import com.example.assessmentkastack.ui.components.PeachPrimary
import com.example.assessmentkastack.util.toFormattedTime

@Composable
fun MessageItem(message: ChatMessageEntity) {
    val isUser = message.sender == "User"
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        Column(
            modifier = Modifier
                .background(
                    color = if (isUser) PeachPrimary else Color(0xFF2A2422),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Text(
                text = message.message,
                color = if (isUser) Color.Black else Color.White,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = message.timestamp.toFormattedTime(),
                color = if (isUser) Color.DarkGray else Color.Gray,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}