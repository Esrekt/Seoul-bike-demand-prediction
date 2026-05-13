package com.ekranfotografim.data.repository

import com.ekranfotografim.data.local.dao.ScreenshotDao
import com.ekranfotografim.data.local.entity.ScreenshotEntity
import com.ekranfotografim.domain.model.Screenshot
import com.ekranfotografim.domain.repository.ScreenshotRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ScreenshotRepositoryImpl @Inject constructor(
    private val dao: ScreenshotDao
) : ScreenshotRepository {
    override fun observeAll(): Flow<List<Screenshot>> = dao.observeAll().map { it.map(::toDomain) }
    override fun observeById(id: String): Flow<Screenshot?> = dao.observeById(id).map { it?.let(::toDomain) }
    override fun search(query: String): Flow<List<Screenshot>> = dao.search(query).map { it.map(::toDomain) }
    override suspend fun save(item: Screenshot) = dao.upsert(item.toEntity())

    private fun toDomain(e: ScreenshotEntity) = Screenshot(e.id, e.uri, e.title, e.ocrText, e.category, e.createdAt, e.reasonHint)
    private fun Screenshot.toEntity() = ScreenshotEntity(id, uri, title, text, category, createdAt, reasonHint)
}
