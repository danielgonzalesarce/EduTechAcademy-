package com.example.edutechacademy.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.edutechacademy.model.Course

class UserViewModel : ViewModel() {
    var name by mutableStateOf("Estudiante")
    var email by mutableStateOf("saraisoto@gmail.com")

    private val _enrolledCourses = mutableStateListOf<Course>()
    val enrolledCourses: List<Course> get() = _enrolledCourses

    fun setUser(newName: String, newEmail: String) {
        name = if (newName.isNotBlank()) newName else "Estudiante"
        email = newEmail
    }

    fun enrollInCourse(course: Course) {
        if (!_enrolledCourses.any { it.id == course.id }) {
            _enrolledCourses.add(course)
        }
    }

    fun isEnrolled(courseId: String): Boolean {
        return _enrolledCourses.any { it.id == courseId }
    }
}
