# Bagian 2 Q3 - Interface `Pemberitahu` dan versi palsu

`commonMain/platform/Pemberitahu.kt`:

```kotlin
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}
```

Implementasi per platform:

| Source set | Kelas | Isi |
| --- | --- | --- |
| `androidMain` | `PemberitahuAndroid` | buat channel `status`, lalu `NotificationManagerCompat.notify` |
| `desktopMain` | `PemberitahuDesktop` | `println("[Notifikasi] ...")` |
| `commonMain` | `PemberitahuPalSu` | simpan ke `mutableListOf<String>()` (untuk uji) |

Pemanggilan di `commonMain` tetap satu:

```kotlin
pemberitahu.tampilkan("Laporan #7", "Diproses")
```

Yang berbeda hanya objek yang disuntikkan dari titik masuk:

```kotlin
// Android
setContent { Tugas8App(PemberitahuAndroid(applicationContext)) }

// Desktop
Tugas8App(PemberitahuDesktop())
```

Bukti Android (`bukti/bagian2-q3-kabar-status.png` dan
`bagian2-q3-logcat-notifikasi.txt`):

```text
I P8_NOTIF: Laporan #7: Diproses
```

`ViewModel`/layar tidak tahu sedang berjalan di platform mana; itu alasan
interface lebih cocok daripada `expect` untuk fitur yang butuh `Context` dan
state.
