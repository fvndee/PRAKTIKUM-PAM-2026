# Bagian 2 Q2 - `PemberitahuPalSu`

```kotlin
class PemberitahuPalSu {
    val pesan: MutableList<String> = mutableListOf()

    fun tampilkan(judul: String, isi: String) {
        pesan += "$judul: $isi"
    }
}
```

Setiap panggilan `tampilkan` menambah satu baris `"judul: isi"` ke daftar.
Tidak ada API platform di sini, jadi kelas ini bisa dipakai di semua target dan
cocok untuk unit test: sesudah `kabar("Laporan #7", "Diproses")`, daftar berisi
`["Laporan #7: Diproses"]`, dan tidak ada dialog atau izin yang harus diminta.
