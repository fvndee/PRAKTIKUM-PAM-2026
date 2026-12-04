# Bagian 1 Q3 - SQLDelight

SQLDelight dipasang lewat plugin Gradle dan dependency coroutine. Skema `.sq`
ditulis di `commonMain`, database dibuat dari generated `LaporKampusDb`, lalu
engine driver disediakan per platform.

Android memakai `AndroidSqliteDriver`; Desktop memakai `JdbcSqliteDriver` dan
file SQLite. Kode query dan repository tetap di `commonMain`, sedangkan hanya
pembuatan driver yang berbeda.

Task `generateSqlDelightInterface` atau task generate terkait membuat tipe Kotlin
dari skema. Jika nama tabel atau kolom salah, generated code tidak cocok dan
build memberi error sebelum query dijalankan.
