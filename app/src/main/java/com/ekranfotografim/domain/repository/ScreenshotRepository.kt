package com.ekranfotografim.domain.repository

import com.ekranfotografim.domain.model.Screenshot
import kotlinx.coroutines.flow.Flow

interface ScreenshotRepository {
    fun observeAll(): Flow<List<Screenshot>>
    fun observeById(id: String): Flow<Screenshot?>
    fun search(query: String): Flow<List<Screenshot>>
    suspend fun save(item: Screenshot)
}
