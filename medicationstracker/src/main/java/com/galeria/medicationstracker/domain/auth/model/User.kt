package com.galeria.medicationstracker.domain.auth.model

import java.time.LocalDate

data class User(
    val id: String,
    val email: String,
    val name: String,
    val weightKg: Float?,
    val heightCm: Float?,
    val dateOfBirth: LocalDate?,
)
