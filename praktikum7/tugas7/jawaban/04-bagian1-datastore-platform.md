# Bagian 1 Q4 - DataStore per platform

Kotlin Multiplatform memakai `expect` di `commonMain` untuk kontrak penyimpanan,
lalu `actual` per platform membuat `DataStore<Preferences>` dengan lokasi file
platform masing-masing.

Android memakai `Context` untuk membuat file di `dataStoreFile("settings.preferences_pb")`.
Desktop memakai lokasi file aplikasi yang stabil, misalnya direktori konfigurasi
user. `commonMain` hanya memakai `data`, key, dan `edit`; detail lokasi file tetap
berada di source set platform.
