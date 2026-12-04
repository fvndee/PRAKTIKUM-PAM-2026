# Bagian 2 Q3 - Tiga test `AsistenViewModel`

`AsistenUiState` memakai sealed interface: `Kosong`, `Saran(saran)`,
`Gagal(pesan)`. `AsistenViewModel(asisten)` menyimpan hasil ke `ui`, dan
`minta(isi)` menjalankan `asisten.sarankan(isi)` di `viewModelScope`.

Fake untuk test:

| Fake | Perilaku |
| --- | --- |
| `AsistenPalsu` (commonMain) | `delay(1000)` lalu `Result.success(...)` |
| `AsistenGagal` (commonTest) | `Result.failure(IllegalStateException("kuota habis"))` |

| Test | Fake | Diharapkan |
| --- | --- | --- |
| `awalKosong` | `AsistenPalsu` | `Kosong` |
| `asistenBerhasilMenampilkanSaran` | `AsistenPalsu` | `Saran` |
| `asistenGagalMenampilkanPesan` | `AsistenGagal` | `Gagal("kuota habis")` |

`delay(1000)` di `AsistenPalsu` tidak membuat test menunggu satu detik karena
`runTest` memakai waktu virtual; `advanceUntilIdle()` langsung memajukannya.

Hasil `:desktopTest`: seluruh kelas lulus (8 test Bagian 1-2 ditambah 3 test ini).
