package com.galeria.medicationstracker.data.medications

import com.galeria.medicationstracker.core.database.dao.MedicationDao
import com.galeria.medicationstracker.data.medications.mapper.toDomain
import com.galeria.medicationstracker.data.medications.mapper.toEntity
import com.galeria.medicationstracker.di.IoDispatcher
import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.domain.medications.repository.MedicationNotFoundException
import com.galeria.medicationstracker.domain.medications.repository.MedicationRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.time.LocalDate
import javax.inject.Inject

class MedicationRepositoryImpl @Inject constructor(
    private val medicationDao: MedicationDao,
    private val idGenerator: IdGenerator,
    @param:IoDispatcher
    private val ioDispatcher: CoroutineDispatcher,
) : MedicationRepository {

    override fun observeMedications(): Flow<List<Medication>> =
        medicationDao.observeMedications()
            .map { entities -> entities.map { it.toDomain() } }
            .flowOn(ioDispatcher)

    override fun observeMedicationsForDate(date: LocalDate): Flow<List<Medication>> =
        medicationDao.observeMedicationsForDate(date, date.dayOfWeek)
            .map { entities -> entities.map { it.toDomain() } }
            .flowOn(ioDispatcher)

    override suspend fun getMedications(): Result<List<Medication>> =
        withContext(ioDispatcher) {
            runCatchingCancellable {
                medicationDao.getMedications().map { it.toDomain() }
            }
        }

    override suspend fun getMedication(medicationId: String): Result<Medication> =
        withContext(ioDispatcher) {
            runCatchingCancellable {
                medicationDao.getMedicationById(medicationId)?.toDomain()
                    ?: throw MedicationNotFoundException(medicationId)
            }
        }

    override suspend fun addMedication(medication: Medication): Result<String> =
        withContext(ioDispatcher) {
            runCatchingCancellable {
                val id = medication.id.ifBlank { idGenerator.generate() }
                val entity = medication.copy(id = id).toEntity()
                medicationDao.insert(entity)
                id
            }
        }

    override suspend fun updateMedication(medication: Medication): Result<Unit> =
        withContext(ioDispatcher) {
            runCatchingCancellable {
                require(medication.id.isNotBlank()) { "Cannot update medication with a blank ID." }
                val updatedRows = medicationDao.update(medication.toEntity())
                if (updatedRows == 0) {
                    throw MedicationNotFoundException(medication.id)
                }
            }
        }

    override suspend fun deleteMedication(medicationId: String): Result<Int> =
        withContext(ioDispatcher) {
            runCatchingCancellable {
                require(medicationId.isNotBlank()) { "Cannot delete medication with a blank ID." }
                medicationDao.deleteMedicationById(medicationId)
            }
        }

    /**
     * Inline helper function to execute suspending blocks wrapped in [Result],
     * while preserving coroutine structured concurrency by rethrowing [CancellationException].
     */
    private inline fun <T> runCatchingCancellable(block: () -> T): Result<T> {
        return try {
            Result.success(block())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Result.failure(e)
        }
    }
}

fun interface IdGenerator {

    fun generate(): String
}