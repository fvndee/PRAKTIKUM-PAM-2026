package com.example.tugas6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // Uji cabang 3xx: hasilnya dicatat di Logcat tag P6_Q4.
        android.util.Log.i("P6_Q4", "301 -> ${artikelStatus(301)}")
        ujiJsonKunciTambahan()
        setContent { Tugas6App() }
    }
}

