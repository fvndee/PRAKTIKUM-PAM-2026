package com.example.tugas7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tugas7.data.DriverFactory
import com.example.tugas7.db.LaporKampusDb

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val factory = DriverFactory(applicationContext)
        val db = LaporKampusDb(factory.createDriver())
        val q = db.laporanQueries
        q.hapusSemua()
        q.simpan(7, "AC mati", "GKU 1 R201", "Ruang panas", "Baru", null)
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Kaki longgar", "Baru", null)
        android.util.Log.i("P7_Q4", q.semua().executeAsList().joinToString(" | "))
        setContent { Tugas7App(factory) }
    }
}


