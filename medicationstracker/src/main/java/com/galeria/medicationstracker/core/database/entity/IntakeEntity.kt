package com.galeria.medicationstracker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.galeria.medicationstracker.domain.medications.model.IntakeStatus
import java.time.Instant
import java.util.UUID

@Entity(
    tableName = "intakes",
    foreignKeys = [
        ForeignKey(
            entity = MedicationEntity::class,
            parentColumns = ["id"],
            childColumns = ["medication_id"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index(value = ["medication_id"]),
        Index(value = ["intake_time"]),
    ],
)
data class IntakeEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    @ColumnInfo(name = "medication_id")
    val medicationId: String,
    @ColumnInfo(name = "preset_time")
    val presetTime: String? = null,
    @ColumnInfo(name = "intake_time")
    val intakeTime: Instant,
    val status: IntakeStatus = IntakeStatus.PENDING,
)


