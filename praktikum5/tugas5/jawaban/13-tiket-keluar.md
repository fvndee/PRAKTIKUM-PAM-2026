# Tiket keluar (Pertemuan 5)

## 1. Isi back stack setelah Daftar, Detail 7, lalu Form, dan apa yang diambil tombol Kembali?

Back stack: `RuteBeranda` -> `RuteDetail(7)` -> `RuteForm`.

Beranda tetap di dasar karena detail dan form dibuka dengan `navigate` biasa
(tanpa `popUpTo`), jadi entri sebelumnya tidak dibuang.

Tombol Kembali (`popBackStack()`) membuang entri teratas, yaitu `RuteForm`, dan
kembali ke `RuteDetail(7)`. Isian form yang belum dikirim hilang bersama entri
itu, sedangkan layar detail muncul lagi dengan keadaannya yang lama (ViewModel
detailnya tidak dibuang). Menekan Kembali sekali lagi membuang `RuteDetail(7)`
dan kembali ke Beranda; sekali lagi menutup aplikasi (Beranda adalah entri
terakhir, bukan tujuan tab yang punya `popUpTo`).

## 2. Kenapa yang dikirim ke layar detail adalah id, bukan objek `Laporan`?

- Id itu kecil dan bisa ditulis ke dalam alamat rute (`@Serializable`), jadi
  rute detail tetap sah setelah proses aplikasi dibunuh dan dipulihkan, atau
  saat dibuka dari tautan luar. Objek utuh tidak bisa diandalkan untuk itu.
- Satu sumber kebenaran. Kalau objek dikirim, detail memegang potret lama:
  status yang diubah di tempat lain tidak akan terlihat. Dengan id, detail
  memuat sendiri dari `PenyimpananLaporan.pantau(id)`, jadi selalu ikut berubah.
- Keadaan "belum ada" tetap bisa dibedakan. Id yang tidak ada menghasilkan
  `TidakDitemukan`, sedangkan objek yang dikirim selalu tampak ada.

## 3. Apa akibatnya kalau pindah tab tanpa `popUpTo`?

Back stack menumpuk satu entri untuk setiap perpindahan tab. Akibatnya:

- Tombol Kembali menelusuri tab yang pernah dibuka satu per satu, bukan keluar
  dari aplikasi dari layar utama. Pengguna harus menekan Kembali berkali-kali.
- Setiap tab yang pernah dibuka tetap hidup di back stack, jadi memori dan
  ViewModel-nya bertahan tanpa dipakai.
- Tab yang sama bisa punya beberapa entri sekaligus, sehingga `launchSingleTop`
  pun tidak menolong dan keadaan tiap entri bercabang.

Karena itu `pindahTab` memakai `popUpTo(graph.findStartDestination().id)
{ saveState = true }` plus `launchSingleTop = true` dan `restoreState = true`:
stack dijaga setinggi satu entri per tab, sementara keadaan tiap tab tetap
tersimpan dan dipulihkan.
