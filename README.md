# Gawean

Aplikasi mobile Android pencarian lowongan kerja berbasis Kotlin & Fragments dengan fitur eksplorasi pekerjaan, bookmark lowongan, daftar lamaran, dan profil.

## Fitur Utama
- **Explore Lowongan Kerja:** Menjelajahi daftar pekerjaan yang tersedia beserta halaman detail lowongan.
- **Saved Jobs & My Jobs:** Menyimpan lowongan favorit dan memantau daftar lamaran pengguna.
- **Manajemen Profil:** Halaman profil pencari kerja terintegrasi navigasi multi-fragment.

## Tech Stack
- **Bahasa & Framework:** Kotlin, Android SDK (XML Layouts, Fragments)
- **Database / Backend:** Local / Static Data Model
- **Autentikasi & Tools:** AndroidX AppCompat, Material Components, Fragment

## Struktur Projek
```text
Gawean/
├── app/src/main/java/com/example/gawean/
│   ├── MainActivity.kt         # Navigasi utama aplikasi
│   ├── explore.kt              # Halaman eksplorasi lowongan
│   ├── JobDetail.kt            # Detail informasi pekerjaan
│   ├── SavedJobFragment1.kt    # Daftar lowongan tersimpan
│   ├── AplicationListFragment.kt
│   └── fragmentprofile.kt      # Profil pengguna
├── app/src/main/res/           # Layout XML & drawable
└── build.gradle.kts
```

## Cara Menjalankan / Build
1. Buka folder projek menggunakan **Android Studio**.
2. Tunggu hingga proses **Gradle Sync** selesai mengunduh seluruh dependensi.
3. Pilih emulator Android atau perangkat fisik (USB Debugging aktif), lalu klik **Run (`Shift + F10`)** atau jalankan:
   ```bash
   ./gradlew assembleDebug
   ```
