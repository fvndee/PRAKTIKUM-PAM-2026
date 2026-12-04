# Bagian 1 Q4 - Baca ulang Langkah 1 dan 2 Modul 8

Ringkasan dua langkah itu:

1. **Langkah 1 — kenali batas `commonMain`.** `commonMain` hanya boleh memakai
   API yang ada di semua target. Mencoba `import android.content.Context` di
   sana langsung gagal (`Unresolved reference 'android'`), jadi kelas khusus
   platform harus tinggal di source set platform.
2. **Langkah 2 — sediakan melalui `expect`/`actual`.** Kebutuhan ditulis sekali
   sebagai `expect fun`, lalu setiap target memberi `actual`. Kalau satu target
   lupa, build gagal dengan `NO_ACTUAL_FOR_EXPECT`, bukan gagal diam-diam saat
   aplikasi dipakai.

Kesimpulan: `commonMain` menyebut **apa**, platform menyediakan **bagaimana**.
Kalau fitur makin besar dan butuh banyak state, `expect`/`actual` diganti
`interface` di `commonMain` yang diimplementasikan per platform dan disuntikkan
lewat konstruktor.
