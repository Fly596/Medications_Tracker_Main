package com.galeria.medicationstracker.domain.medications.repository

import com.galeria.medicationstracker.domain.medications.model.Medication
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class MedicationNotFoundException(medicationId: String) :
    NoSuchElementException("Medication with id '$medicationId' not found.")

/**
 * Repository interface defining operations for Medication data access.
 *
 * Suspending operations return [Result] to explicitly communicate operation outcomes.
 * Reactive streams return [Flow].
 */
interface MedicationRepository {

    /**
     * Observes all medications as a reactive stream.
     */
    fun observeMedications(): Flow<List<Medication>>

    fun observeMedicationsForDate(date: LocalDate): Flow<List<Medication>>

    /**
     * Retrieves all medications once as a list.
     */
    suspend fun getMedications(): Result<List<Medication>>

    suspend fun getMedication(medicationId: String): Result<Medication>
    suspend fun addMedication(medication: Medication): Result<String>
    suspend fun updateMedication(medication: Medication): Result<Unit>
    suspend fun deleteMedication(medicationId: String): Result<Unit>
    //fun getTodayIntakes(): Flow<List<Medication>>
}
