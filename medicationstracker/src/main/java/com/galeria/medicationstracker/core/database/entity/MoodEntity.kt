package com.galeria.medicationstracker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.Instant
import java.util.UUID

@Entity(
    tableName = "mood",
    indices = [
        Index(value = ["mood_value"])]
)
data class MoodEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    @ColumnInfo(name = "mood_value")
    val moodValue: Int,
    val notes: String? = null,
    @ColumnInfo(name = "created_at")
    val createdAt: Instant = Instant.now()
)

