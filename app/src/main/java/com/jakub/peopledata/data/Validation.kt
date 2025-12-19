package com.jakub.peopledata.data

object Validation {
    fun isEmailValid(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
}