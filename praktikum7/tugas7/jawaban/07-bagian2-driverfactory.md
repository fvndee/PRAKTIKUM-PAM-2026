# Bagian 2 Q3 - `DriverFactory`

`DriverFactory` adalah `expect` di `commonMain`; Android dan Desktop menyediakan
`actual` sendiri. Android menggunakan `AndroidSqliteDriver` dengan
`applicationContext` dan `laporkampus.db`. Desktop menggunakan
`JdbcSqliteDriver("jdbc:sqlite:laporkampus.db", ...)` dan membuat schema saat
membuka database.

Kedua platform menghasilkan `SqlDriver` untuk `LaporKampusDb.Schema`. Query
SQLDelight dan repository tetap berada di `commonMain`.
