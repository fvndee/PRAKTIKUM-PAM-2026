# Bagian 2 Q4 - Periksa riwayat git

Perintah dari modul:

```bash
git log -p | grep -c "GEMINI_API_KEY="
```

Hasil di repo ini: **2 baris**, dan keduanya bukan kunci:

```text
+   GEMINI_API_KEY=
+GEMINI_API_KEY=
```

Dua baris itu berasal dari:

1. `local.properties.example` (contoh kosong untuk anggota kelompok), dan
2. potongan kode di `jawaban/05-bagian2-q1-kunci-api.md`.

Yang penting adalah tidak ada **nilai** kunci. Diperiksa dengan pola kunci
Gemini yang sebenarnya:

```bash
git log -p | grep -c "GEMINI_API_KEY=AIza"
```

Hasil: **0**.

## Kenapa hasilnya 0 untuk nilai kunci

- `local.properties` ada di `.gitignore`, jadi isinya tidak pernah masuk commit.
- Kunci tidak pernah ditulis di kode, test, atau dokumentasi.
- Android menerima kunci lewat `BuildConfig`, Desktop lewat variabel
  lingkungan; keduanya diisi di mesin masing-masing.

Kalau suatu saat angka pertama bukan 0, artinya ada kunci sungguhan yang
ter-commit dan harus segera dicabut (revoke) di AI Studio, bukan sekadar
dihapus dari commit terakhir.
