package com.ekranfotografim.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "screenshots")
data class ScreenshotEntity(
    @PrimaryKey val id: String,
    val uri: String,
    val title: String,
    val ocrText: String,
    val category: String,
    val createdAt: Long,
    val reasonHint: String,
    val isPremiumInsightGenerated: Boolean = false
)
