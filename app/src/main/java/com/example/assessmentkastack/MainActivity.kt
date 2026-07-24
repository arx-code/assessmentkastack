package com.example.assessmentkastack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.assessmentkastack.data.worker.SyncManager
import com.example.assessmentkastack.di.DataStoreModule
import com.example.assessmentkastack.di.DatabaseModule
import com.example.assessmentkastack.di.RepositoryModule
import com.example.assessmentkastack.navigation.NavGraph
import com.example.assessmentkastack.ui.chat.ChatViewModel
import com.example.assessmentkastack.ui.home.HomeViewModel
import com.example.assessmentkastack.ui.onboarding.OnboardingViewModel
import com.example.assessmentkastack.ui.theme.AssessmentKaStackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Manual Dependency Injection Wiring
        val userPreferences = DataStoreModule.provideUserPreferences(this)
        val database = DatabaseModule.provideDatabase(this)
        val userRepository = RepositoryModule.provideUserRepository(userPreferences)
        val chatRepository = RepositoryModule.provideChatRepository(database)

        // Initialize WorkManager Sync Engine
        SyncManager(this).scheduleSync()

        // ViewModels
        val onboardingViewModel = OnboardingViewModel(userRepository)
        val homeViewModel = HomeViewModel()
        val chatViewModel = ChatViewModel(chatRepository)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    NavGraph(
                        onboardingViewModel = onboardingViewModel,
                        homeViewModel = homeViewModel,
                        chatViewModel = chatViewModel
                    )
                }
            }
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AssessmentKaStackTheme {
        Greeting("Android")
    }

}