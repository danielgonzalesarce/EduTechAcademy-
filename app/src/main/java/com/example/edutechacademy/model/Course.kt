package com.example.edutechacademy.model

import androidx.annotation.DrawableRes

data class Course(
    val id: String,
    val title: String,
    val instructor: String,
    val level: String,
    val category: String,
    val description: String,
    val duration: String,
    @DrawableRes val imageRes: Int,
    val isPopular: Boolean = false,
    val isNew: Boolean = false
)
