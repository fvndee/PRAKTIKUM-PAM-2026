package com.example.tugas7.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.tugas7.db.LaporKampusDb
import java.util.Properties

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        val driver = JdbcSqliteDriver("jdbc:sqlite:laporkampus.db", Properties(), LaporKampusDb.Schema)
        LaporKampusDb.Schema.create(driver)
        return driver
    }
}
