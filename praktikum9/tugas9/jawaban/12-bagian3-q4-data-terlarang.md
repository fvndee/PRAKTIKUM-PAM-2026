# Bagian 3 Q4 - Daftar data yang tidak boleh dikirim ke AI

Tema kelompok: laporan fasilitas kampus.

| Data | Kirim? | Alasan |
| --- | --- | --- |
| Deskripsi kerusakan | ya | inti klasifikasi |
| Nama gedung / lokasi umum | ya | sudah publik di kampus |
| NIM | tidak | identitas pribadi, tidak diperlukan |
| Nomor HP / email pelapor | tidak | identitas & spam |
| Nama orang (pelapor/petugas) | tidak | tidak mengubah kategori |
| Foto wajah / selfie | tidak | data biometrik |
| Foto bukti kerusakan | tidak (versi ini) | gambar belum dikirim; cukup deskripsi |
| Token sesi / kunci API | tidak | rahasia |
| Riwayat laporan lain | tidak | di luar kebutuhan |

## Penerapannya di kode

- `susunPrompt` hanya menerima `deskripsi`; tidak ada parameter nama/NIM/HP.
- Deskripsi dipotong `take(1000)` dan dimasukkan sebagai data di antara `<<<`.
- Layar tidak menampilkan kolom NIM/HP pada alur asisten.
- Pengguna diberi tahu: "AI hanya menyarankan; kamu yang memutuskan."

Kalau nanti foto ikut dikirim, foto harus diproses di perangkat (kompres,
hapus metadata) dan diberi tahu ke pengguna bahwa gambarnya diproses layanan AI.
