package com.example.edutechacademy.data

import com.example.edutechacademy.R
import com.example.edutechacademy.model.Course

object MockData {
    val courses = listOf(
        Course(
            id = "1",
            title = "Kotlin para Principiantes",
            instructor = "Ana García",
            level = "Básico",
            category = "Programación",
            description = "Aprende los fundamentos de Kotlin desde cero para crear aplicaciones Android modernas.",
            duration = "10 horas",
            imageRes = R.drawable.img_kotlin,
            isPopular = true
        ),
        Course(
            id = "2",
            title = "Diseño UI/UX Avanzado",
            instructor = "Carlos Pérez",
            level = "Avanzado",
            category = "Diseño",
            description = "Domina las herramientas de diseño y principios de experiencia de usuario para interfaces complejas.",
            duration = "25 horas",
            imageRes = R.drawable.img_uiux,
            isNew = true
        ),
        Course(
            id = "3",
            title = "Estrategias de Negocios Digitales",
            instructor = "Laura Martínez",
            level = "Intermedio",
            category = "Negocios",
            description = "Lleva tu negocio al siguiente nivel con estrategias digitales efectivas y marketing online.",
            duration = "15 horas",
            imageRes = R.drawable.img_business
        ),
        Course(
            id = "4",
            title = "Android Jetpack Compose",
            instructor = "Roberto Sánchez",
            level = "Intermedio",
            category = "Programación",
            description = "Aprende a construir interfaces declarativas y modernas con Jetpack Compose.",
            duration = "20 horas",
            imageRes = R.drawable.img_compose,
            isPopular = true,
            isNew = true
        ),
        Course(
            id = "5",
            title = "Illustrator para Creativos",
            instructor = "Elena Torres",
            level = "Básico",
            category = "Diseño",
            description = "Domina Adobe Illustrator y crea ilustraciones vectoriales impresionantes.",
            duration = "12 horas",
            imageRes = R.drawable.img_illustrator
        ),
        Course(
            id = "6",
            title = "Finanzas para Emprendedores",
            instructor = "Miguel Ruiz",
            level = "Básico",
            category = "Negocios",
            description = "Conceptos clave de finanzas para gestionar tu emprendimiento de forma exitosa.",
            duration = "8 horas",
            imageRes = R.drawable.img_finance
        )
    )
}
