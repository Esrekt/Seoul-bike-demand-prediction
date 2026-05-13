package com.ekranfotografim.domain.usecase

import com.ekranfotografim.domain.repository.ScreenshotRepository
import javax.inject.Inject

class ObserveScreenshotsUseCase @Inject constructor(private val repository: ScreenshotRepository) {
    operator fun invoke() = repository.observeAll()
}
