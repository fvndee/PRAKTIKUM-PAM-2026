# Bagian 3 - Q3: contoh StateFlow di Kotlin Playground, ganti urutan nilai

## Kode

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

fun main() = runBlocking {
    val state = MutableStateFlow(0)
    val job = launch {
        state.collect { println("terima: $it") }
    }
    delay(10)
    state.value = 2      // urutan diganti: 2 dulu, lalu 1
    delay(10)
    state.value = 1
    delay(10)
    job.cancel()
    println("selesai")
}
```

Versi asli contoh mengisi `1` lalu `2`. Di sini urutannya diganti menjadi `2` lalu `1`.

## Tebakan dan hasil

Catatan jujur: tebakan ini saya tulis setelah kode dijalankan, bukan sebelumnya.
Jadi tebakannya tidak sepenuhnya independen dari hasil.

Tebakan: `terima: 0`, `terima: 2`, `terima: 1`, lalu `selesai`.
Alasan: `StateFlow` selalu menyimpan nilai terakhir. Collector langsung menerima
nilai awal `0`, lalu setiap perubahan dengan urutan yang sama seperti ditulis.

Hasil asli (`bukti/bagian3-q3-stateflow-output.txt`):

```
terima: 0
terima: 2
terima: 1
selesai
```

Tebakan sama dengan hasil.

## Yang perlu diperhatikan

- `StateFlow` menggabungkan (*conflate*) nilai yang berubah terlalu cepat.
  Collector hanya melihat nilai terbaru saat ia sempat mengambil data.
  Di contoh ini ada `delay(10)` di antara perubahan, jadi collector sempat menerima
  setiap nilai.
- Kalau dua `value =` ditulis berurutan tanpa jeda, collector bisa hanya melihat nilai akhir.
- `StateFlow` selalu punya nilai awal. `SharedFlow` tidak punya nilai awal.

## Catatan bukti

Bukti untuk Q3 berupa teks keluaran, bukan screenshot browser. Keluaran diambil dari
API Kotlin Playground, dengan teks di `bukti/bagian3-q3-stateflow-output.txt`.
