package com.ekranfotografim.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ekranfotografim.data.local.entity.ScreenshotEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScreenshotDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: ScreenshotEntity)

    @Query("SELECT * FROM screenshots WHERE id = :id LIMIT 1")
    fun observeById(id: String): Flow<ScreenshotEntity?>

    @Query("SELECT * FROM screenshots ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<ScreenshotEntity>>

    @Query("SELECT s.* FROM screenshots s JOIN screenshotsFts f ON s.rowid = f.rowid WHERE screenshotsFts MATCH :query ORDER BY s.createdAt DESC")
    fun search(query: String): Flow<List<ScreenshotEntity>>
}
