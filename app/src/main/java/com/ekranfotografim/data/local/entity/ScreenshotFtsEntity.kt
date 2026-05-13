package com.ekranfotografim.data.local.entity

import androidx.room.Entity
import androidx.room.Fts4

@Fts4(contentEntity = ScreenshotEntity::class)
@Entity(tableName = "screenshotsFts")
data class ScreenshotFtsEntity(
    val title: String,
    val ocrText: String,
    val category: String
)
