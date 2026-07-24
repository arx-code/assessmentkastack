package com.example.assessmentkastack.ui.home

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.abs

data class HomeState(
    val isListening: Boolean = false,
    val isKeyboardVisible: Boolean = false,
    val audioAmplitude: Float = 0f
)

class HomeViewModel : ViewModel() {

    private val _homeState = MutableStateFlow(HomeState())
    val homeState: StateFlow<HomeState> = _homeState.asStateFlow()

    private var audioRecordJob: Job? = null
    private var audioRecord: AudioRecord? = null

    fun toggleAuraMode() {
        val currentlyListening = _homeState.value.isListening
        if (currentlyListening) {
            stopListening()
        } else {
            startListening()
        }
    }

    fun toggleKeyboard() {
        _homeState.update { it.copy(isKeyboardVisible = !it.isKeyboardVisible) }
    }

    @SuppressLint("MissingPermission")
    private fun startListening() {
        _homeState.update { it.copy(isListening = true) }

        audioRecordJob?.cancel()
        audioRecordJob = viewModelScope.launch(Dispatchers.IO) {
            val sampleRate = 44100
            val channelConfig = AudioFormat.CHANNEL_IN_MONO
            val audioFormat = AudioFormat.ENCODING_PCM_16BIT
            val minBufferSize = AudioRecord.getMinBufferSize(sampleRate, channelConfig, audioFormat)

            try {
                audioRecord = AudioRecord(
                    MediaRecorder.AudioSource.MIC,
                    sampleRate,
                    channelConfig,
                    audioFormat,
                    minBufferSize
                )

                if (audioRecord?.state == AudioRecord.STATE_INITIALIZED) {
                    audioRecord?.startRecording()
                    val buffer = ShortArray(minBufferSize)

                    while (isActive && _homeState.value.isListening) {
                        val readSize = audioRecord?.read(buffer, 0, buffer.size) ?: 0
                        if (readSize > 0) {
                            var maxSample = 0
                            for (i in 0 until readSize) {
                                val absVal = abs(buffer[i].toInt())
                                if (absVal > maxSample) {
                                    maxSample = absVal
                                }
                            }
                            // Normalize amplitude scale between 0.0f and 1.0f
                            val normalizedAmplitude = (maxSample / 32767f).coerceIn(0f, 1f)
                            _homeState.update { it.copy(audioAmplitude = normalizedAmplitude) }
                        }
                        delay(40) // Update UI smooth @ ~25fps
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                stopListeningInternal()
            }
        }
    }

    private fun stopListening() {
        _homeState.update { it.copy(isListening = false, audioAmplitude = 0f) }
        audioRecordJob?.cancel()
        stopListeningInternal()
    }

    private fun stopListeningInternal() {
        try {
            audioRecord?.stop()
            audioRecord?.release()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            audioRecord = null
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopListeningInternal()
    }
}