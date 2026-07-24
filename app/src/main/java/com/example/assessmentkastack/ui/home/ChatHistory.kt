package com.example.assessmentkastack.ui.home

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import com.example.assessmentkastack.data.database.entity.ChatMessageEntity
import com.example.assessmentkastack.ui.chat.MessageItem

@Composable
fun ChatHistory(
    pagedMessages: LazyPagingItems<ChatMessageEntity>,
    listState: LazyListState,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        state = listState,
        modifier = modifier,
        reverseLayout = true
    ) {
        items(
            count = pagedMessages.itemCount,
            key = pagedMessages.itemKey { it.id }
        ) { index ->
            val message = pagedMessages[index]
            message?.let { MessageItem(message = it) }
        }
    }
}