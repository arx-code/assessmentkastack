package com.example.assessmentkastack.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.assessmentkastack.data.database.dao.ChatDao
import com.example.assessmentkastack.data.database.entity.ChatMessageEntity
import com.example.assessmentkastack.model.ChatMessage
import com.example.assessmentkastack.utils.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

class ChatRepository(private val chatDao: ChatDao) {
    fun getPagedMessages(): Flow<PagingData<ChatMessageEntity>> {
        return Pager(
            config = PagingConfig(pageSize = Constants.PAGE_SIZE, enablePlaceholders = false),
            pagingSourceFactory = { chatDao.getMessagesPaged() }
        ).flow
    }

    suspend fun saveMessage(message: ChatMessage) {
        val entity = ChatMessageEntity(
            id = message.id,
            sender = message.sender,
            message = message.message,
            timestamp = message.timestamp,
            meta = message.meta
        )
        chatDao.insertMessage(entity)
    }

    suspend fun processMessageWithPipeline(text: String) {
        // Simulate remote processing / AI API delay
        delay(1500)
    }
}