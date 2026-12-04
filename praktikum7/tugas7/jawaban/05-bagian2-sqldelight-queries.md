# Bagian 2 Q1 - `Laporan.sq`

`Laporan.sq` mendefinisikan tabel `LaporanEntity` dan empat query bernama:
`semua`, `byId`, `simpan`, `hapusSemua`.

- `id` adalah `INTEGER NOT NULL PRIMARY KEY`.
- `judul`, `lokasi`, `deskripsi`, `status` adalah `TEXT NOT NULL`.
- `petugas` nullable karena server mungkin belum memberi petugas.
- `byId` memakai parameter `?`, bukan interpolasi SQL.
- `simpan` memakai `INSERT OR REPLACE`, jadi ID sama mengganti baris lama.

SQLDelight menghasilkan fungsi Kotlin bertipe dari query ini saat Gradle
menjalankan task generate.
