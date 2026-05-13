# EkranFotografım (MVP Foundation)

Kotlin + Jetpack Compose + MVVM + Hilt + Room + ML Kit OCR temelli, privacy-first screenshot intelligence uygulaması için production-grade temel iskelet.

## Mimari
- **Offline-first:** tüm temel OCR, indeksleme ve arama cihaz üzerinde.
- **Katmanlar:** `data`, `domain`, `feature`, `core`, `service`, `worker`.
- **Arama:** Room FTS4 tablosu ile hızlı tam metin arama.
- **DI:** Hilt modülleri ile DB/Repo bağımlılık yönetimi.
- **UI:** Compose + Navigation.

## MVP Akışı
1. Onboarding
2. Galeri izni
3. Screenshot seçimi/tarama
4. OCR extraction (ML Kit)
5. Room kayıt
6. FTS arama
7. Detay + öneriler

## Roadmap (Gelişmiş AI)
- Smart Collections
- Semantic Search (on-device embedding + rerank)
- Memory resurfacing (Bugün/1 yıl önce)
- Takvim/harita/kontak aksiyonları
- Premium sınırları ve etik monetization

## Android Studio'da Çalıştırma (Adım Adım)
1. **Android Studio aç** → **Open** → bu klasörü seç: `Seoul-bike-demand-prediction`.
2. Gradle senkronizasyonu gelsin; JDK olarak **17** seçili olmalı.
3. SDK Manager'dan Android API 35 ve gerekli Build-Tools paketlerini kur.
4. Sol üstten run configuration olarak `app` seç.
5. Bir emülatör aç (API 30+) veya fiziksel cihaz bağla (USB debugging açık).
6. **Run ▶** ile uygulamayı başlat.

### Olası İlk Kurulum Notları
- Proje henüz **MVP iskelet** aşamasında: onboarding/home/search/detail ekranları temel haliyle açılır.
- OCR pipeline, MediaStore screenshot tarama, WorkManager job akışı bir sonraki iterasyonda genişletilecek.
- Eğer `kapt`/`ksp` ile ilgili sync uyarısı görürsen, Android Studio'da **Gradle JDK = 17** olduğundan emin ol.

### Komut Satırından Çalıştırma
```bash
./gradlew :app:assembleDebug
./gradlew :app:installDebug
```

### Bende Şu An Ne Yapıldı?
- Android app modülü oluşturuldu (`:app`).
- Jetpack Compose + Navigation temel ekran akışı kuruldu.
- Hilt DI ve Room + FTS arama altyapısı eklendi.
- ML Kit Text Recognition ve WorkManager bağımlılıkları bağlandı.
- Türkçe/İngilizce kaynak yapısı başlatıldı.
