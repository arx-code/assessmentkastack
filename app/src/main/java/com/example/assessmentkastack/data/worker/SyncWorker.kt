package com.example.assessmentkastack.data.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.assessmentkastack.data.database.dao.ChatDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class SyncWorker(
    appContext: Context,
    workerParams: WorkerParameters,
    private val chatDao: ChatDao
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        try {
            val unsyncedMessages = chatDao.getUnsyncedMessages().first()
            val syncTimestamp = System.currentTimeMillis()

            if (unsyncedMessages.isNotEmpty()) {
                // Perform backend network sync here
            }

            val cleaned = unsyncedMessages.map {
                it.copy(isDirty = false, lastSyncedAt = syncTimestamp)
            }
            chatDao.insertOrUpdate(cleaned)

            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}