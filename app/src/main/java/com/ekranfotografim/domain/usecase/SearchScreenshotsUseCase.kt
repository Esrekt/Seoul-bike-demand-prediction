package com.ekranfotografim.domain.usecase

import com.ekranfotografim.domain.repository.ScreenshotRepository
import javax.inject.Inject

class SearchScreenshotsUseCase @Inject constructor(private val repository: ScreenshotRepository) {
    operator fun invoke(query: String) = if (query.isBlank()) repository.observeAll() else repository.search(query)
}
