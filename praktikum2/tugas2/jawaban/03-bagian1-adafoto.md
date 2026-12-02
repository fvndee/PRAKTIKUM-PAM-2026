# Bagian 1 · Pertanyaan 3 — `adaFoto()` tanpa `!!`

```kotlin
fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()
```

`fotoUrl` bertipe `String?`. `isNullOrBlank()` adalah extension pada `CharSequence?` yang mengembalikan `true` untuk `null` **dan** untuk string kosong atau berisi spasi saja. Jadi satu panggilan sudah menutup dua keadaan, tanpa `?.` dan tanpa `!!`.

Kenapa bukan `!!`:

```kotlin
fun Laporan.adaFotoSalah(): Boolean = fotoUrl!!.isNotBlank()3
```

`!!` memerintah compiler "anggap pasti tidak null". Kalau ternyata `null`, baris itu melempar `NullPointerException` dan aplikasi crash — laporan tanpa foto, yang notabene keadaan sah, justru jadi penyebab crash. `isNullOrBlank()` mengembalikan `false` dengan tenang.

Alternatif setara: `fotoUrl?.isNotBlank() == true`. Sama aman, lebih berbelit. Kalau yang dibutuhkan panjang, `fotoUrl?.length ?: 0` (pola ini dipakai di slide "Tebak dulu").
