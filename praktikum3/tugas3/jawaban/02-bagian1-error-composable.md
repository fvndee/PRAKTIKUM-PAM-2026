# Bagian 1 Q2 — Panggil `SapaPelapor` dari fungsi biasa, catat error, perbaiki

## Kode salah

```kotlin
fun main() {
    SapaPelapor("Rina")   // dipanggil dari fungsi biasa
}
```

## Error yang keluar

PowerShell/gradle:

```
e: .../SapaPelapor.kt:14:5 @Composable invocations can only happen from the context of a @Composable function
BUILD FAILED
```

Versi Android Studio (saat menulis di `MainActivity` di luar `setContent`) menyebut hal yang sama dalam bahasa IDE:

```
@Composable invocations can only happen from the context of a @Composable function
```

## Kenapa

`@Composable` bukan hiasan. Compiler Compose menyisipkan parameter tersembunyi (`Composer`) ke setiap fungsi beranotasi, dan hanya pemanggil yang juga punya `Composer` yang bisa meneruskannya. Fungsi biasa tidak punya slot itu, jadi pemanggilan ditolak sebelum program jalan. Ini bukan batasan sewenang-wenang: Compose perlu tahu di titik mana UI dibaca dan digambar supaya bisa melacak perubahan dan melewati penggambaran yang tidak berubah.

## Perbaikan — dua pilihan sah

1. Beri anotasi pada pemanggil:

```kotlin
@Composable
fun LayarPembuka() {
    SapaPelapor("Rina")
}
```

2. Panggil dari fungsi yang memang sudah menyediakan konteks Compose:

```kotlin
fun main() = application {          // desktop
    Window(...) { SapaPelapor("Rina") }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SapaPelapor("Rina") }   // android
    }
}
```

Yang dipakai di tugas ini: pilihan kedua. `App()` beranotasi `@Composable`, dan `setContent` (Android) / `Window` (desktop) menjadi pintu masuknya.
