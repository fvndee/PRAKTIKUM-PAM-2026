# Bagian 1 Q1 - Prompt seadanya tiga kali

> Catatan jujur: AI Studio tidak dijalankan karena tidak ada kunci API di
> lingkungan ini, jadi keluaran di bawah adalah **tebakan beralasan** yang
> kemudian dipakai sebagai dasar menyusun prompt di Q2. Kolom "hasil" bukan
> kutipan AI Studio.

Prompt seadanya yang diuji (dikirim tiga kali):

```text
Tentukan kategori laporan ini: rusak
```

| Kiriman | Tebakan jawaban | Bentuk |
| --- | --- | --- |
| 1 | "Laporan ini termasuk kategori kerusakan umum." | paragraf |
| 2 | "Kategori: kerusakan fasilitas." | satu baris |
| 3 | "Bisa termasuk kerusakan ringan; sebaiknya dicek petugas." | saran, bukan kategori |

## Apa bedanya

- **Panjang dan bentuk berubah**: paragraf, satu baris, lalu kalimat saran.
- **Isi berubah**: "kerusakan umum" vs "kerusakan fasilitas" vs "kerusakan
  ringan" — tidak ada satu label yang bisa dipakai kode.
- **Tidak ada jaminan daftar**: AI mengarang kategori yang tidak ada di form.

Penyebabnya: prompt tidak menyebut peran, konteks (daftar kategori/gedung),
format (JSON), dan contoh. Akibatnya keluaran bebas dan tidak bisa
`decodeFromString` dengan andal.

## Kesimpulan

Supaya bisa dipakai kode, prompt harus mengunci empat hal: peran, konteks,
format JSON sesuai skema, dan satu contoh. Itu yang disusun di Q2.
