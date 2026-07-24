package com.example.assessmentkastack.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assessmentkastack.data.repository.UserRepository
import com.example.assessmentkastack.util.Validation
import com.example.assessmentkastack.model.UserProfile
import com.example.assessmentkastack.utils.Constants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingUiState(
    val profile: UserProfile = UserProfile(),
    val errorText: String = "",
    val isOtpSent: Boolean = false
)

class OnboardingViewModel(private val repository: UserRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.userProfile.collect { savedProfile ->
                _uiState.update { it.copy(profile = savedProfile) }
            }
        }
    }

    fun updateDetails(name: String, ageStr: String, phone: String) {
        val age = ageStr.toIntOrNull() ?: 0
        _uiState.update {
            it.copy(
                profile = it.profile.copy(name = name, age = age, phone = phone),
                errorText = ""
            )
        }
    }

    fun sendOtp() {
        val current = _uiState.value.profile
        if (!Validation.isValidName(current.name) ||
            !Validation.isValidAge(current.age.toString()) ||
            !Validation.isValidPhone(current.phone)
        ) {
            _uiState.update { it.copy(errorText = "Invalid input: Name, Age, and 10-digit Phone required.") }
            return
        }
        _uiState.update { it.copy(isOtpSent = true, errorText = "") }
    }

    fun verifyOtp(otp: String, onSuccess: () -> Unit) {
        if (otp == Constants.MOCK_OTP) {
            _uiState.update { it.copy(errorText = "") }
            onSuccess()
        } else {
            _uiState.update { it.copy(errorText = "Invalid OTP") }
        }
    }

    fun finishInitialization(traits: List<String>, onComplete: () -> Unit) {
        viewModelScope.launch {
            val updated = _uiState.value.profile.copy(traits = traits)
            repository.saveUserProfile(updated)
            onComplete()
        }
    }
}