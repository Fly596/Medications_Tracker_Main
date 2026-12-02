package com.galeria.medicationstracker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.Instant
import java.time.LocalDate
import java.util.UUID

@Entity(
    tableName = "users",
    indices = [
        Index(value = ["email"], unique = true),
    ],
)
data class UserEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val email: String,
    val name: String,
    @ColumnInfo(name = "weight_kg")
    val weightKg: Float? = null,
    @ColumnInfo(name = "height_cm")
    val heightCm: Float? = null,
    @ColumnInfo(name = "date_of_birth")
    val dateOfBirth: LocalDate? = null,
    @ColumnInfo(name = "created_at")
    val createdAt: Instant = Instant.now(),
)
