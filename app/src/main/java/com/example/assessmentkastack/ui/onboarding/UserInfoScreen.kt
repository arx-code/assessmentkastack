package com.example.assessmentkastack.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assessmentkastack.ui.components.AuraTextField
import com.example.assessmentkastack.ui.components.PrimaryButton

@Composable
fun UserInfoScreen(
    state: OnboardingUiState,
    onUpdate: (String, String, String) -> Unit,
    onSendOtp: () -> Unit,
    onVerifyOtp: (String) -> Unit
) {
    var name by remember { mutableStateOf(state.profile.name) }
    var age by remember { mutableStateOf(if (state.profile.age > 0) state.profile.age.toString() else "") }
    var phone by remember { mutableStateOf(state.profile.phone) }
    var otp by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121010))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top = 16.dp)) {
            Text("Identity Verification", style = MaterialTheme.typography.headlineLarge.copy(color = Color.White, fontWeight = FontWeight.Bold))
            Text("Set up your credentials to sync with Aura.", style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray), textAlign = TextAlign.Center)
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1A1A)),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                AuraTextField(value = name, onValueChange = { name = it; onUpdate(name, age, phone) }, label = "Full Name")
                AuraTextField(value = age, onValueChange = { age = it; onUpdate(name, age, phone) }, label = "Age", keyboardType = KeyboardType.Number)
                AuraTextField(value = phone, onValueChange = { phone = it; onUpdate(name, age, phone) }, label = "Phone (10 digits)", keyboardType = KeyboardType.Phone)

                if (state.isOtpSent) {
                    AuraTextField(value = otp, onValueChange = { otp = it }, label = "Enter OTP (Mock: 1234)", keyboardType = KeyboardType.Number)
                }

                if (state.errorText.isNotEmpty()) {
                    Text(text = state.errorText, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        PrimaryButton(
            text = if (!state.isOtpSent) "Send OTP" else "Verify & Continue",
            onClick = { if (!state.isOtpSent) onSendOtp() else onVerifyOtp(otp) }
        )
    }
}