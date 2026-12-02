# Bagian 1 Q4 — `contentDescription` untuk tiga ikon aplikasi

`contentDescription` adalah teks yang dibacakan pembaca layar (TalkBack/VoiceOver). Aturannya: tulis **apa yang dilakukan** ikon itu bagi pengguna, bukan nama gambarnya.

| Ikon | `contentDescription` | Kenapa |
|---|---|---|
| Tambah (FAB di layar daftar) | `"Buat laporan"` | Ikon `+` bukan sekadar "tambah", tapi membuka form laporan baru |
| Lokasi (di baris kartu) | `"Lokasi laporan"` | Membaca "GKU 1 R201" saja tidak menjelaskan bahwa itu lokasi, bukan judul |
| Status / peringatan prioritas | `"Prioritas tinggi"` | Warna merah saja tidak terbaca oleh tunanetra; teks ini yang menyampaikan artinya |

Kesalahan yang dihindari:

- `contentDescription = "ikon tambah"` — mendeskripsikan gambar, bukan aksi. Pengguna tunanetra dengar "ikon tambah, tombol" tanpa tahu apa yang terjadi.
- `contentDescription = null` untuk ikon yang punya aksi — benar hanya untuk gambar hiasan yang informasinya sudah ada di teks sebelahnya. FAB tidak punya teks, jadi `null` membuat tombol tanpa nama.
- `contentDescription = "Ikon panah"` untuk tombol kembali — seharusnya "Kembali".

Aturan praktis: kalau ikon bisa diketuk, `contentDescription` harus berupa kata kerja. Kalau ikon murni hiasan dan sudah dijelaskan teks di sebelahnya, `null` boleh dan disarankan supaya pembaca layar tidak mengulang.

Implementasi di proyek ini: `FloatingActionButton` memakai teks `"+"` dengan maksud aksesibilitas yang sama; saat ikon dari `material-icons` tersedia, ganti isinya dengan `Icon(imageVector = Icons.Default.Add, contentDescription = "Buat laporan")`.
