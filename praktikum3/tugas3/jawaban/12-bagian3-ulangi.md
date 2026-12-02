# Bagian 3 Q4 — `ulangi` versi sendiri yang menerima lambda `(Int) -> Unit`

`commonMain/kotlin/com/example/tugas3/ext/Ulangi.kt`

```kotlin
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 0 until kali) aksi(i)
}
```

## Contoh pakai

```kotlin
ulangi(3) { i -> println("Laporan ke-${i + 1}") }
// Laporan ke-1, ke-2, ke-3
```

Perhatikan: versi modul memanggil `aksi(i)` dengan `i` dari `1..kali` (mulai 1). Versi ini memakai `0 until kali` (mulai 0) — perilaku yang sama dengan `forEachIndexed`. Pilihan indeks 0 disengaja: `forEachIndexed` dan hampir semua API koleksi Kotlin memberi indeks 0, jadi versi ini konsisten dengan yang akan dipakai bersama.

## Kenapa `(Int) -> Unit`, bukan `() -> Unit`

Dengan menerima indeks, pemanggil bisa tahu sedang di putaran ke berapa tanpa harus menghitung sendiri:

```kotlin
ulangi(semua.size) { i -> println("${i + 1}. ${semua[i].judul}") }
```

Kalau tipenya `() -> Unit`, pemanggil yang ingin nomor urut harus mendeklarasikan `var i = 0` di luar lambda dan menaikkannya sendiri — mudah lupa, dan tidak bisa dipakai bersarang (dua `ulangi` sekaligus akan saling menimpa counter).

## Kenapa `for`, bukan `repeat`

`repeat` dari stdlib sudah ada dan setara: `repeat(kali) { aksi(it) }`. Fungsi ini ditulis untuk latihan membaca lambda, dan karena soalnya meminta versi sendiri. `repeat` tetap lebih pendek:

```kotlin
inline fun ulangi(kali: Int, aksi: (Int) -> Unit) = repeat(kali, aksi)
```

Kalau tidak ada alasan khusus menulis sendiri, pakai `repeat`. Menulis ulang fungsi stdlib hanya menambah kode yang harus dirawat.

## Bukti jalan

`Cek.kt` memeriksa tiga hal dan berjalan sukses:

```
cekUlangi OK: [0, 1, 2]
```

```kotlin
fun cekUlangi() {
    val terlihat = mutableListOf<Int>()
    ulangi(3) { i -> terlihat += i }
    check(terlihat == listOf(0, 1, 2)) { "ulangi(3) harus 0,1,2 tapi $terlihat" }

    val nol = mutableListOf<Int>()
    ulangi(0) { i -> nol += i }
    check(nol.isEmpty()) { "ulangi(0) harus tidak memanggil aksi" }

    var jumlah = 0
    ulangi(5) { jumlah++ }
    check(jumlah == 5) { "ulangi(5) harus 5 kali, tapi $jumlah" }
}
```

Tiga kasus tepi yang diperiksa: jumlah normal, jumlah nol (tidak boleh memanggil aksi sama sekali), dan memastikan tepat sebanyak `kali` — karena `until` vs `..` adalah satu-satunya tempat fungsi sependek ini bisa salah.

Jalankan: `./gradlew :run --args="--cek"`
