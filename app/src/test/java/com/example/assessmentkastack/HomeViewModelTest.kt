package com.example.assessmentkastack

import com.example.assessmentkastack.ui.home.HomeViewModel
import com.example.assessmentkastack.util.MainCoroutineRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private lateinit var viewModel: HomeViewModel

    @Before
    fun setUp() {
        viewModel = HomeViewModel()
    }

    @Test
    fun initialState_isDefaultValues() = runTest {
        val state = viewModel.homeState.value
        assertFalse("Keyboard overlay should be hidden by default", state.isKeyboardVisible)
        assertFalse("Voice listening mode should be inactive by default", state.isListening)
        assertEquals("Initial audio amplitude should be zero", 0f, state.audioAmplitude, 0.001f)
    }

    @Test
    fun toggleKeyboard_togglesIsKeyboardVisibleState() = runTest {
        // Initial state check
        assertFalse(viewModel.homeState.value.isKeyboardVisible)

        // First toggle -> Open
        viewModel.toggleKeyboard()
        assertTrue("Keyboard should be visible after toggle", viewModel.homeState.value.isKeyboardVisible)

        // Second toggle -> Close
        viewModel.toggleKeyboard()
        assertFalse("Keyboard should be hidden after second toggle", viewModel.homeState.value.isKeyboardVisible)
    }

    @Test
    fun toggleAuraMode_togglesIsListeningState() = runTest {
        // Initial state check
        assertFalse(viewModel.homeState.value.isListening)

        // First toggle -> Start listening
        viewModel.toggleAuraMode()
        assertTrue("Listening mode should be active after toggle", viewModel.homeState.value.isListening)

        // Second toggle -> Stop listening
        viewModel.toggleAuraMode()
        assertFalse("Listening mode should be inactive after second toggle", viewModel.homeState.value.isListening)
    }

    @Test
    fun toggleKeyboard_maintainsStateWhileListeningIsActive() = runTest {
        // Enable listening
        viewModel.toggleAuraMode()
        assertTrue(viewModel.homeState.value.isListening)

        // Open keyboard overlay
        viewModel.toggleKeyboard()

        val state = viewModel.homeState.value
        assertTrue("Keyboard should be visible", state.isKeyboardVisible)
        assertTrue("Listening mode should still remain active", state.isListening)
    }
}