# Bagian 2 Q2 - Tipe hasil generated SQLDelight

Setelah `generateSqlDelightInterface`, SQLDelight membuat `LaporanEntity` dan
`LaporanQueries` di `build/generated/sqldelight/...`.

Tipe kolom mengikuti SQL:

| Kolom | SQL | Kotlin generated |
| --- | --- | --- |
| `id` | `INTEGER NOT NULL PRIMARY KEY` | `Long` |
| `judul` | `TEXT NOT NULL` | `String` |
| `lokasi` | `TEXT NOT NULL` | `String` |
| `deskripsi` | `TEXT NOT NULL` | `String` |
| `status` | `TEXT NOT NULL` | `String` |
| `petugas` | `TEXT` | `String?` |

`NOT NULL` menjadi tipe non-null. Kolom nullable tanpa `NOT NULL` menjadi tipe
nullable. Generated files adalah hasil build, jangan diedit manual; perubahan
sumber tetap dibuat di `.sq`.
