package com.example.edutechacademy.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    var name by mutableStateOf("Estudiante")
    var email by mutableStateOf("usuario@ejemplo.com")

    fun setUser(newName: String, newEmail: String) {
        name = if (newName.isNotBlank()) newName else "Estudiante"
        email = newEmail
    }
}
