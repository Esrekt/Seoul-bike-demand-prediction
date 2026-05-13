package com.ekranfotografim.core.di

import android.content.Context
import androidx.room.Room
import com.ekranfotografim.data.local.AppDatabase
import com.ekranfotografim.data.repository.ScreenshotRepositoryImpl
import com.ekranfotografim.domain.repository.ScreenshotRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun provideDb(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "ekran_fotografim.db").build()

    @Provides fun provideScreenshotDao(db: AppDatabase) = db.screenshotDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {
    @Binds abstract fun bindRepo(impl: ScreenshotRepositoryImpl): ScreenshotRepository
}
