package com.galeria.medicationstracker.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import com.galeria.medicationstracker.core.database.entity.MoodEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao : BaseDao<MoodEntity> {

    @Query("SELECT * FROM mood")
    fun observeMoods(): Flow<List<MoodEntity>>

    @Query("SELECT * FROM mood WHERE id = :id")
    suspend fun getMoodById(id: String): MoodEntity
}