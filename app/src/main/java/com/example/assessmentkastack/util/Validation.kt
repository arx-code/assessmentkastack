package com.example.assessmentkastack.util

object Validation {
    fun isValidName(name: String): Boolean = name.isNotBlank()

    fun isValidAge(ageStr: String): Boolean {
        val age = ageStr.toIntOrNull()
        return age != null && age in 1..120
    }

    fun isValidPhone(phone: String): Boolean {
        return phone.length == 10 && phone.all { it.isDigit() }
    }
}