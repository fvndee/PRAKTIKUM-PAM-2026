# Tiket keluar P7

1. Layar membaca dari database supaya data terakhir langsung tersedia saat offline.
Jaringan hanya memperbarui database; kegagalan request tidak menghapus cache.

2. Berkas `.sq` berisi SQL: tabel dan query bernama. SQLDelight mengubahnya saat
build menjadi kelas entity, fungsi query bertipe, dan akses database Kotlin.

3. DataStore cukup untuk beberapa nilai kecil key-value seperti tema gelap,
pengaturan, atau nama pelapor. SQLDelight lebih tepat untuk banyak baris yang
perlu dicari, diurutkan, difilter, diubah sebagian, atau diamati dengan `Flow`.
