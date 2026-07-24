package com.example.assessmentkastack.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.assessmentkastack.data.database.entity.ChatMessageEntity
import com.example.assessmentkastack.data.repository.ChatRepository
import com.example.assessmentkastack.model.ChatMessage
import com.example.assessmentkastack.state.PipelineState
import com.example.assessmentkastack.utils.Constants
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : ViewModel() {

    private val _pipelineState = MutableStateFlow<PipelineState>(PipelineState.Idle)
    val pipelineState: StateFlow<PipelineState> = _pipelineState.asStateFlow()

    val pagedMessages: Flow<PagingData<ChatMessageEntity>> =
        chatRepository.getPagedMessages().cachedIn(viewModelScope)

    private var activeJob: Job? = null

    fun sendMessage(text: String) {
        activeJob?.cancel()

        activeJob = viewModelScope.launch(ioDispatcher) {
            try {
                // Fixed: Typing object doesn't accept arguments
                _pipelineState.value = PipelineState.Typing
                delay(100)

                _pipelineState.value = PipelineState.Validating
                if (text.isBlank()) {
                    // Fixed: Error data class takes only 1 argument (message: String)
                    _pipelineState.value = PipelineState.Error("Message cannot be empty")
                    return@launch
                }

                chatRepository.saveMessage(ChatMessage(sender = "User", message = text))

                _pipelineState.value = PipelineState.Processing
                withTimeout(Constants.PROCESSING_TIMEOUT_MS) {
                    chatRepository.processMessageWithPipeline(text)
                }

                val response = "Aura Response: Received '$text'"
                // Fixed: Responding object doesn't accept arguments
                _pipelineState.value = PipelineState.Responding
                chatRepository.saveMessage(ChatMessage(sender = "Aura", message = response))
                delay(800)

                _pipelineState.value = PipelineState.Idle

            } catch (e: TimeoutCancellationException) {
                // Fixed: Error takes single String parameter
                _pipelineState.value = PipelineState.Error("Processing timed out (8s limit)")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Fixed: Error takes single String parameter
                _pipelineState.value = PipelineState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}