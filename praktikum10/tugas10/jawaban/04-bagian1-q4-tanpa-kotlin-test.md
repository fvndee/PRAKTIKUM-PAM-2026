# Bagian 1 Q4 - Versi tanpa `kotlin.test` di Kotlin Playground

Kotlin Playground tidak menyediakan `kotlin.test` secara bawaan, jadi assert
diganti fungsi kecil sendiri (`jawaban/playground/TanpaKotlinTest.kt`):

```kotlin
fun cek(nama: String, syarat: Boolean) {
    if (syarat) println("LULUS $nama") else println("GAGAL $nama")
}

cek("formKosongTidakBisaDikirim", FormLaporanUiState().bisaKirim == false)
```

Hasil di Playground:

```text
LULUS formKosongTidakBisaDikirim
LULUS judulDanLokasiTerisiBisaDikirim
LULUS judulHanyaSpasiTidakBisaDikirim
LULUS sedangMengirimTidakBisaLagi
```

Yang hilang dibanding `kotlin.test`:

| Di `kotlin.test` | Di Playground |
| --- | --- |
| `@Test` dijalankan test runner | dipanggil manual dari `main` |
| `assertFalse`/`assertTrue` melempar exception | `cek()` hanya mencetak `GAGAL`, proses tetap lanjut |
| laporan XML/HTML dari Gradle | harus dibaca sendiri dari keluaran konsol |

Kesimpulan: aturan `bisaKirim` bisa diperiksa tanpa framework, tetapi test yang
gagal tidak otomatis menggagalkan build. Karena itu di proyek tetap dipakai
`kotlin.test` + `:desktopTest`.
