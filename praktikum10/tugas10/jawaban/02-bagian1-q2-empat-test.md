# Bagian 1 Q2 - Empat test `bisaKirim`

Pola **Arrange, Act, Assert**: siapkan state, ambil nilainya, periksa hasilnya.

| Test | Arrange | Act | Assert |
| --- | --- | --- | --- |
| `formKosongTidakBisaDikirim` | `FormLaporanUiState()` | `state.bisaKirim` | `assertFalse` |
| `judulDanLokasiTerisiBisaDikirim` | judul `"AC mati"`, lokasi `"GKU 1 R201"` | `state.bisaKirim` | `assertTrue` |
| `judulHanyaSpasiTidakBisaDikirim` | judul `"   "`, lokasi terisi | `state.bisaKirim` | `assertFalse` |
| `sedangMengirimTidakBisaLagi` | judul+lokasi terisi, `sedangMengirim = true` | `state.bisaKirim` | `assertFalse` |

Hasil `./gradlew :desktopTest` (`bukti/bagian1-q2-empat-test.txt`):

```text
tests=4 failures=0 errors=0
LULUS formKosongTidakBisaDikirim[desktop]
LULUS judulHanyaSpasiTidakBisaDikirim[desktop]
LULUS sedangMengirimTidakBisaLagi[desktop]
LULUS judulDanLokasiTerisiBisaDikirim[desktop]
```

Nama test ditulis sebagai kalimat perilaku. Saat merah, nama itu langsung
menunjuk aturan mana yang rusak tanpa perlu membuka isi test.
