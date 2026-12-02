# Bagian 1 · Pertanyaan 1 — Ketik ulang `Laporan`, `StatusLaporan`, `label()`, `ringkas()`

Kode: `src/commonMain/kotlin/com/example/tugas2/model/`

| Berkas | Isi |
|---|---|
| `Laporan.kt` | `data class Laporan` — semua properti `val`, `fotoUrl: String?`, `status` default `Baru` |
| `StatusLaporan.kt` | `sealed class StatusLaporan` — `Baru`, `Diproses(petugas)`, `Selesai(catatan)` |
| `LaporanExt.kt` | extension `StatusLaporan.label()` dan `Laporan.ringkas()` |

Kata kunci `data` memberi `equals`, `hashCode`, `toString`, dan `copy` tanpa menulis sendiri. Semua properti `val` membuat `Laporan` tidak bisa diubah di tempat: perubahan status lewat `copy`, seperti kebiasaan yang dipakai di minggu 4.

`sealed class` dipilih karena status laporan hanya punya tiga kemungkinan, dan tiap kemungkinan boleh membawa data sendiri (`petugas`, `catatan`). Karena daftarnya tertutup, `when` diperiksa habis oleh compiler. `data object Baru` dipakai karena `Baru` tidak membawa data, sehingga identitasnya tunggal dan `toString`-nya rapi ("Baru") bukan alamat objek.
