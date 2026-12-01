package com.galeria.medicationstracker.domain.medications.repository

import com.galeria.medicationstracker.core.database.dao.IntakeDao
import com.galeria.medicationstracker.domain.medications.model.Intake
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface IntakeRepository {

    fun observeIntakesForDate(date: LocalDate): Flow<List<Intake>>
}

class IntakeRepositoryImpl(private val intakeDao: IntakeDao) {

    override fun observeIntakesForDate(date: LocalDate): Flow<List<Intake>> {
        return intakeDao.observeIntakesForDate(date)
    }
}