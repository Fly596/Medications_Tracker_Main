package com.galeria.medicationstracker.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import com.galeria.medicationstracker.core.database.entity.IntakeEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for handling [IntakeEntity] operations in Room.
 */
@Dao
interface IntakeDao : BaseDao<IntakeEntity> {

    @Query("SELECT * FROM intakes WHERE id = :id")
    suspend fun getIntakeById(id: String): IntakeEntity?

    @Query("SELECT * FROM intakes WHERE intake_time >= :startMillis AND intake_time < :endMillis")
    fun observeIntakesForDateRange(
        startMillis: Long,
        endMillis: Long
    ): Flow<List<IntakeEntity>>

    @Query("SELECT * FROM intakes WHERE medication_id = :medicationId ORDER BY intake_time DESC")
    fun observeIntakesForMedication(medicationId: String): Flow<List<IntakeEntity>>

    @Query("DELETE FROM intakes WHERE medication_id = :medicationId")
    suspend fun deleteIntakesForMedication(medicationId: String)

    @Query("DELETE FROM intakes")
    suspend fun clearAll()

    @Query("SELECT * FROM intakes")
    fun observeIntakes(): Flow<List<IntakeEntity>>

    @Query("SELECT * FROM intakes WHERE medication_id  = :medicationId ORDER BY intake_time DESC")
    suspend fun getIntakesForMedication(medicationId: String): List<IntakeEntity>
}
