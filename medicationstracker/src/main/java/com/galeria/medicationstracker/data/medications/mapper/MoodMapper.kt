package com.galeria.medicationstracker.data.medications.mapper

import com.galeria.medicationstracker.core.database.entity.MoodEntity
import com.galeria.medicationstracker.domain.profile.model.Mood

fun Mood.toEntity(): MoodEntity = MoodEntity(
    id = id,
    moodValue = moodValue,
    notes = notes,
    createdAt = createdAt
)

fun MoodEntity.toDomain(): Mood = Mood(
    id = id,
    moodValue = moodValue,
    notes = notes,
    createdAt = createdAt
)