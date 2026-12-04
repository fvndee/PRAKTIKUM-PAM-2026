# Bagian 2 Q4 - Tabel pola fitur platform

Fitur contoh: kamera foto bukti.

| Pertanyaan | Kamera (foto bukti) |
| --- | --- |
| Kapan diminta? | Saat pengguna menekan `Ambil foto bukti`, bukan saat aplikasi dibuka. |
| Kalau ditolak? | Form tetap terbuka, laporan tetap bisa dikirim tanpa foto, dan layar menampilkan `Izin kamera dimatikan. Aktifkan bila perlu.` plus tombol `Buka Pengaturan` setelah penolakan permanen. |
| Di desktop? | Tidak ada kamera; tombol membuka pemilih berkas (atau menampilkan bahwa kamera tidak tersedia) dan hasilnya `null`/berkas pilihan. |
| Versi palsu untuk uji? | `PengambilFotoPalSu` mengembalikan `ByteArray` contoh, jadi test tidak perlu dialog izin maupun perangkat. |

Pola yang sama dipakai `Pemberitahu`: Android mengirim notifikasi, desktop
mencetak ke konsol, dan versi palsu menyimpan pesan ke list. Intinya: kebutuhan
sama, jalur gagal tetap punya jalan keluar, dan versi palsu membuat perilaku
bisa diuji tanpa perangkat.
