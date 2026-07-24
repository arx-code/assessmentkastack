package com.example.assessmentkastack.data.database

import androidx.room.TypeConverter
import com.example.assessmentkastack.model.MessageMeta
import com.google.gson.Gson

class Converter {
    private val gson = Gson()

    @TypeConverter
    fun fromMessageMeta(meta: MessageMeta?): String = gson.toJson(meta)

    @TypeConverter
    fun toMessageMeta(json: String): MessageMeta = gson.fromJson(json, MessageMeta::class.java)
}