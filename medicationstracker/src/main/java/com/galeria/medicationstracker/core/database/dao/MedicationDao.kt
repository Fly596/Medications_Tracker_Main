package com.galeria.medicationstracker.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import com.galeria.medicationstracker.core.database.entity.MedicationEntity
import kotlinx.coroutines.flow.Flow
import java.time.DayOfWeek
import java.time.LocalDate

/**
 * Data Access Object for handling [MedicationEntity] table operations in Room.
 */
@Dao
interface MedicationDao : BaseDao<MedicationEntity> {

    @Query("SELECT * FROM medications")
    fun observeMedications(): Flow<List<MedicationEntity>>

    @Query("SELECT * FROM medications")
    suspend fun getMedications(): List<MedicationEntity>

    @Query("SELECT * FROM medications WHERE id = :medicationId")
    suspend fun getMedicationById(medicationId: String): MedicationEntity?

    @Query(
        """
        SELECT * FROM medications 
        WHERE (start_date IS NULL OR start_date <= :date)
          AND (end_date IS NULL OR end_date >= :date)
          AND days_of_week LIKE '%' || :dayOfWeek || '%'
        """
    )
    fun observeMedicationsForDate(
        date: LocalDate,
        dayOfWeek: DayOfWeek
    ): Flow<List<MedicationEntity>>

    @Query("DELETE FROM medications WHERE id = :medicationId")
    suspend fun deleteMedicationById(medicationId: String): Int

    @Query("DELETE FROM medications")
    suspend fun clearAll()
}