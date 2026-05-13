package com.ekranfotografim.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ekranfotografim.data.local.dao.ScreenshotDao
import com.ekranfotografim.data.local.entity.ScreenshotEntity
import com.ekranfotografim.data.local.entity.ScreenshotFtsEntity

@Database(entities = [ScreenshotEntity::class, ScreenshotFtsEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun screenshotDao(): ScreenshotDao
}
