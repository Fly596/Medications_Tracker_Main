package com.galeria.medicationstracker.domain.profile.model

import java.time.Instant

data class Mood(
    val id: String,
    val moodValue: Int,
    val notes: String?,
    val createdAt: Instant
)
