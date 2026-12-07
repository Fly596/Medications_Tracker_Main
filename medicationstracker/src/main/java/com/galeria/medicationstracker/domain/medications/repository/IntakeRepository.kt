package com.galeria.medicationstracker.domain.medications.repository

import com.galeria.medicationstracker.core.database.dao.IntakeDao
import com.galeria.medicationstracker.data.medications.mapper.toDomain
import com.galeria.medicationstracker.data.medications.mapper.toEntity
import com.galeria.medicationstracker.domain.medications.model.Intake
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.ZoneOffset
import javax.inject.Inject

interface IntakeRepository {

    fun observeIntakesForDate(date: LocalDate): Flow<List<Intake>>

    suspend fun addIntake(intake: Intake)
}

class IntakeRepositoryImpl @Inject constructor(private val intakeDao: IntakeDao) : IntakeRepository {

    override fun observeIntakesForDate(date: LocalDate): Flow<List<Intake>> {
        return intakeDao.observeIntakesForDateRange(
            startMillis = date.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli(),
            endMillis = date.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli()
        ).map { intakeEntities ->
            intakeEntities.map { it.toDomain() }
        }
    }

    override suspend fun addIntake(intake: Intake) {
        intakeDao.insert(intake.toEntity())
    }
}