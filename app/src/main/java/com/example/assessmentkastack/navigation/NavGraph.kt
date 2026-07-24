package com.example.assessmentkastack.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.assessmentkastack.ui.chat.ChatViewModel
import com.example.assessmentkastack.ui.home.HomeScreen
import com.example.assessmentkastack.ui.home.HomeViewModel
import com.example.assessmentkastack.ui.onboarding.OnboardingViewModel
import com.example.assessmentkastack.ui.onboarding.PersonalityScreen
import com.example.assessmentkastack.ui.onboarding.UserInfoScreen
import com.example.assessmentkastack.ui.onboarding.ValuePropScreen

@Composable
fun NavGraph(
    onboardingViewModel: OnboardingViewModel,
    homeViewModel: HomeViewModel,
    chatViewModel: ChatViewModel,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.ValueProp.route,
        modifier = modifier
    ) {
        composable(Routes.ValueProp.route) {
            ValuePropScreen(
                onNext = { navController.navigate(Routes.UserInfo.route) }
            )
        }

        composable(Routes.UserInfo.route) {
            val state by onboardingViewModel.uiState.collectAsState()
            UserInfoScreen(
                state = state,
                onUpdate = onboardingViewModel::updateDetails,
                onSendOtp = onboardingViewModel::sendOtp,
                onVerifyOtp = { otp ->
                    onboardingViewModel.verifyOtp(otp) {
                        navController.navigate(Routes.Personality.route)
                    }
                }
            )
        }

        composable(Routes.Personality.route) {
            val state by onboardingViewModel.uiState.collectAsState()
            PersonalityScreen(
                initialTraits = state.profile.traits,
                onComplete = { traits ->
                    onboardingViewModel.finishInitialization(traits) {
                        navController.navigate(Routes.Home.route) {
                            popUpTo(Routes.ValueProp.route) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(Routes.Home.route) {
            HomeScreen(
                navController = navController,
                homeViewModel = homeViewModel,
                chatViewModel = chatViewModel
            )
        }
    }
}