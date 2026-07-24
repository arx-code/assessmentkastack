package com.example.assessmentkastack.di

import android.content.Context
import androidx.room.Room
import com.example.assessmentkastack.data.database.AppDatabase
import com.example.assessmentkastack.utils.Constants

object DatabaseModule {
    fun provideDatabase(context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            Constants.DATABASE_NAME
        ).build()
    }
}