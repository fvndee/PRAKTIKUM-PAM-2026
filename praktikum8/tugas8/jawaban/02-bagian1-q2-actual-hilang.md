# Bagian 1 Q2 - Hapus sementara `actual fun getar()` di desktopMain

Kode normal:

```kotlin
// commonMain/platform/Getar.kt
expect fun getar()

// androidMain/platform/Getar.android.kt
actual fun getar() { /* Vibrator / VibratorManager, 200 ms */ }

// desktopMain/platform/Getar.desktop.kt
actual fun getar() { println("Desktop tidak mendukung getar") }
```

Berkas `Getar.desktop.kt` dihapus sementara, lalu
`./gradlew :compileKotlinDesktop`. Hasil (`bukti/bagian1-q2-error-actual.txt`):

```text
e: .../platform/Getar.kt:4:1 The 'expect' declaration 'getar' has no 'actual'
   declaration in module '<commonMain> for JVM'.
   > Kotlin compiler: NO_ACTUAL_FOR_EXPECT
```

Jadi `expect` tanpa `actual` **menggagalkan build**, bukan gagal saat aplikasi
jalan. Itu yang diinginkan: fitur platform yang lupa dibuat langsung ketahuan
saat kompilasi, bukan saat pengguna menekan tombol.

Setelah berkas dikembalikan, `:compileKotlinDesktop` sukses lagi. Perilakunya:
Android bergetar 200 ms; Desktop mencetak `Desktop tidak mendukung getar`.
