package com.ekranfotografim.domain.usecase

import com.ekranfotografim.domain.model.Screenshot
import com.ekranfotografim.domain.repository.ScreenshotRepository
import java.util.UUID
import javax.inject.Inject

class SeedDemoDataUseCase @Inject constructor(private val repository: ScreenshotRepository) {
    suspend operator fun invoke() {
        val now = System.currentTimeMillis()
        listOf(
            Screenshot(UUID.randomUUID().toString(), "content://demo/1", "React Hooks Notu", "useEffect dependency array", "Yazılım", now - 4000000, "Teknik not"),
            Screenshot(UUID.randomUUID().toString(), "content://demo/2", "Beyaz Ayakkabı", "Sepete ekle 1.999 TL", "Alışveriş", now - 8000000, "Ürün takibi"),
            Screenshot(UUID.randomUUID().toString(), "content://demo/3", "Konser Etkinliği", "12.07.2026 saat 20:00", "Etkinlikler", now - 12000000, "Etkinlik hatırlatma")
        ).forEach { repository.save(it) }
    }
}
