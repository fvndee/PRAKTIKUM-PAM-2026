# Bagian 2 Q3 - `DriverFactory`

`DriverFactory` adalah `expect` di `commonMain`, karena kode bersama hanya perlu
meminta `SqlDriver`. Android membuat `AndroidSqliteDriver` dengan
`applicationContext` dan nama file `laporkampus.db`. Desktop membuat
`JdbcSqliteDriver` dengan URL `jdbc:sqlite:laporkampus.db` dan memastikan schema
terbuat.

Kedua target tetap memakai generated `LaporKampusDb.Schema`. Implementasi driver
berbeda karena akses database platform berbeda; query dan repository tetap sama.
