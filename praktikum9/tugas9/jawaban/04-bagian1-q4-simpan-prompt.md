# Bagian 1 Q4 - Prompt versi pertama disimpan

Prompt versi 1 disimpan di dua tempat:

| Berkas | Untuk siapa |
| --- | --- |
| `ai/Prompt.kt` | kode; sumber kebenaran |
| `ai/PROMPT.md` | manusia; dibaca saat review dan dibawa ke minggu 10 |

Alasannya:

- Prompt adalah bagian dari perilaku aplikasi, jadi harus ikut di-review seperti
  kode, bukan hanya diketik di AI Studio lalu hilang.
- Kalau daftar kategori/gedung berubah, `PROMPT.md` dan `Prompt.kt` bisa
  dibandingkan untuk memastikan tidak ada yang tertinggal.
- Versi berikutnya cukup menambah bagian "versi 2" di berkas yang sama,
  sehingga riwayat perubahan prompt tersimpan di git.

Yang **tidak** disimpan: kunci API dan data pribadi pelapor.
