package com.galeria.medicationstracker.core.database.dao

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Update
import androidx.room.Upsert

/**
 * Base DAO interface defining generic CRUD operations for Room entities.
 *
 * @param T The entity type handled by this DAO.
 */
interface BaseDao<T> {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(entity: T): Long

    @Upsert
    suspend fun upsert(entity: T): Long

    @Upsert
    suspend fun upsertAll(entities: List<T>)

    @Update
    suspend fun update(entity: T): Int

    @Delete
    suspend fun delete(entity: T): Int
}