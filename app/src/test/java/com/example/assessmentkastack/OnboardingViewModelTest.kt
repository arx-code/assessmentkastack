package com.example.assessmentkastack

import com.example.assessmentkastack.data.repository.UserRepository
import com.example.assessmentkastack.ui.onboarding.OnboardingViewModel
import com.example.assessmentkastack.util.MainCoroutineRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.mockito.Mockito.`when`

@OptIn(ExperimentalCoroutinesApi::class)
class OnboardingViewModelTest {

    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private lateinit var mockUserRepository: UserRepository
    private lateinit var viewModel: OnboardingViewModel

    @Before
    fun setUp() {
        mockUserRepository = mock()

        // Alternative standard Mockito syntax:
        // Explicitly pass <UserRepository> to avoid type inference errors
        mockUserRepository = mock<UserRepository>()

        // Specify generic type for flowOf() or pass dummy value
//        whenever(mockUserRepository.getUserProfile()).thenReturn(flowOf())
        whenever(mockUserRepository.userProfile).thenReturn(flowOf())

        viewModel = OnboardingViewModel(mockUserRepository)
    }

    @Test
    fun onboardingViewModel_initialState_isNotNull() = runTest {
        val initialState = viewModel.uiState.value
        assertNotNull("Initial UI state should not be null", initialState)
    }
}