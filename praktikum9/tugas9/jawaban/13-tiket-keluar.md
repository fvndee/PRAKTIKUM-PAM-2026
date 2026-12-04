# Tiket keluar P9

## 1. Kenapa keluaran AI tidak boleh langsung dipakai tanpa skema

Keluaran bebas berbentuk paragraf dan berubah tiap panggilan (sudah dicatat di
Bagian 1 Q1), sehingga tidak bisa `decodeFromString`. Dengan
`responseMimeType: application/json` + `responseSchema`, model dipaksa memilih
`kategori`, `gedung`, dan `urgensi` dari daftar yang sama dengan form. Hasilnya
bisa dibaca kode dan divalidasi.

## 2. Apa yang dilakukan saat AI gagal

- Tampilkan pesan singkat + `Coba lagi`; jangan buka stack trace ke pengguna.
- Form tetap bisa diisi dan laporan tetap bisa dikirim tanpa saran.
- 429/kunci salah: jangan mengulang otomatis terus-menerus; beri tahu pengguna.
- Jawaban kosong/JSON rusak: anggap gagal, jangan mengisi form dengan tebakan.

## 3. Kenapa kunci API tidak boleh ada di aplikasi

APK bisa dibongkar; kunci di dalamnya sama dengan membagikannya ke semua orang,
lalu kuota dan biaya jadi tanggungan pemilik kunci. Di latihan ini kunci hanya
ada di `local.properties` (tidak ter-commit). Untuk rilis sungguhan, permintaan
AI harus lewat server perantara milik kelompok; aplikasi tidak memegang kunci.
