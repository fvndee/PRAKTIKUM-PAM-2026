# Bagian 3 - Repository dan tiga keadaan layar

`Sumber<T>` menjadi kontrak data. `SumberLaporanJaringan` mengimplementasikan
kontrak itu memakai `ApiLaporan`, lalu mengubah `LaporanDto` menjadi `Laporan`
melalui `keLaporan()`.

`DaftarUiState` memakai sealed interface:

- `Memuat` saat request berjalan
- `Berhasil(laporan)` saat data diterima
- `Gagal(pesan)` saat request gagal

`LaporanViewModel` memanggil `sumber.semua()` dalam `viewModelScope`, mengubah
state menjadi `Memuat`, lalu `Berhasil` atau `Gagal`. CancellationException
dilempar ulang agar pembatalan coroutine tidak dianggap error biasa.

Layar menampilkan spinner, daftar, atau pesan error. Tombol `Coba lagi`
memanggil `muat()`.

`pesanUntuk()` menerjemahkan timeout, error 4xx, error 5xx, dan kegagalan
koneksi menjadi pesan yang bisa dipahami pengguna.
