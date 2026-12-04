package com.example.tugas7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tugas7.data.DriverFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val factory = DriverFactory(applicationContext)
        if (applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE != 0) {
            val q = com.example.tugas7.db.LaporKampusDb(factory.createDriver()).laporanQueries
            android.util.Log.i("P7_Q4", "queryDemo=${q.semua().executeAsList().filter { it.id == 9008L || it.id == 9007L }}")
        }
        setContent { Tugas7App(factory) }
    }
}


