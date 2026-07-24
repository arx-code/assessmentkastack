package com.example.assessmentkastack.data.repository

import com.example.assessmentkastack.data.database.dao.ReminderDao
import com.example.assessmentkastack.data.database.entity.ReminderEntity
import com.example.assessmentkastack.model.Reminder

class ReminderRepository(private val reminderDao: ReminderDao) {
    suspend fun addReminder(reminder: Reminder) {
        val entity = ReminderEntity(
            id = reminder.id,
            title = reminder.title,
            scheduledTime = reminder.scheduledTime
        )
        reminderDao.insertReminder(entity)
    }
}