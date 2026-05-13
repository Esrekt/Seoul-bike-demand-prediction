package com.ekranfotografim.service.ai

import com.ekranfotografim.domain.model.Screenshot
import javax.inject.Inject

class InsightGenerator @Inject constructor() {
    fun suggestions(item: Screenshot): List<String> {
        val text = item.text.lowercase()
        val out = mutableListOf<String>()
        if (Regex("\\b\\d{1,2}[./-]\\d{1,2}[./-]\\d{2,4}\\b").containsMatchIn(text)) out += "Tarih tespit edildi: Takvime eklemeyi öner."
        if ("http" in text || "www." in text) out += "Link bulundu: tek tıkla açılabilir."
        if (Regex("\\+?\\d[\\d\\s-]{8,}").containsMatchIn(text)) out += "Telefon numarası tespit edildi: Kişilere ekleme öner."
        if ("react" in text || "kotlin" in text || "fun " in text) out += "Kod notu olabilir: metni kopyalanabilir modda aç."
        if ("uçuş" in text || "bilet" in text || "pnr" in text) out += "Seyahat içeriği gibi görünüyor: Seyahat koleksiyonuna ekle."
        if (out.isEmpty()) out += "Genel not/screenshot: arşive kaydedildi ve aranabilir hale getirildi."
        return out
    }

    fun reason(item: Screenshot): String = when (item.category.lowercase()) {
        "alışveriş" -> "Bu screenshot muhtemelen ürün/fiyat karşılaştırması için kaydedilmiş."
        "yazılım" -> "Bu screenshot teknik referans olarak saklanmış olabilir."
        "seyahat" -> "Bu screenshot bir plan/bilet bilgisini unutmamak için kaydedilmiş olabilir."
        else -> "Bu screenshot daha sonra tekrar bakmak için kaydedilmiş görünüyor."
    }
}
