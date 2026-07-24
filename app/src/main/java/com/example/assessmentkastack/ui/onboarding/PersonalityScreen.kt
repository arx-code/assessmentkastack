package com.example.assessmentkastack.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assessmentkastack.ui.components.PrimaryButton
import com.example.assessmentkastack.ui.components.TraitChip

@Composable
fun PersonalityScreen(
    initialTraits: List<String>,
    onComplete: (List<String>) -> Unit
) {
    val traitsList = remember {
        listOf(
            Pair("Calm", Icons.Default.WbSunny),
            Pair("Witty", Icons.Default.Celebration),
            Pair("Analytical", Icons.Default.Psychology),
            Pair("Supportive", Icons.Default.FavoriteBorder),
            Pair("Creative", Icons.Default.Palette),
            Pair("Professional", Icons.Default.WorkOutline)
        )
    }

    val selectedTraits = remember { mutableStateListOf<String>().apply { addAll(initialTraits) } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121010))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Define Personality", style = MaterialTheme.typography.headlineLarge.copy(color = Color.White, fontWeight = FontWeight.Bold))
            Spacer(modifier = Modifier.height(8.dp))
            Text("Choose 3 traits for your Aura. These will shape its responses.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray), textAlign = TextAlign.Center)
        }

        Column(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
            traitsList.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
                    row.forEach { (title, icon) ->
                        val isSelected = selectedTraits.contains(title)
                        TraitChip(
                            title = title,
                            icon = icon,
                            isSelected = isSelected,
                            onSelect = {
                                if (isSelected) selectedTraits.remove(title)
                                else if (selectedTraits.size < 3) selectedTraits.add(title)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .background(Color(0xFF252020), CircleShape)
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Text("Selected: ${selectedTraits.size} of 3", style = MaterialTheme.typography.bodyMedium.copy(color = Color.White, fontWeight = FontWeight.Medium))
            }
            Spacer(modifier = Modifier.height(20.dp))
            PrimaryButton(
                text = "Finish Initialization",
                enabled = selectedTraits.size == 3,
                onClick = { onComplete(selectedTraits.toList()) }
            )
        }
    }
}