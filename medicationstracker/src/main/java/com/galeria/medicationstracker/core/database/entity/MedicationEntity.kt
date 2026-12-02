package com.galeria.medicationstracker.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.galeria.medicationstracker.data.MedicationForm
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID

@Entity(
    tableName = "medications",
    indices = [Index(value = ["start_date", "end_date"])]
)
data class MedicationEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val dosage: String,
    val form: MedicationForm,
    @ColumnInfo(name = "start_date")
    val startDate: LocalDate? = null,
    @ColumnInfo(name = "end_date")
    val endDate: LocalDate? = null,
    @ColumnInfo(name = "days_of_week")
    val daysOfWeek: List<DayOfWeek> = emptyList(),
    @ColumnInfo(name = "intake_time")
    val intakeTime: LocalTime,
)

