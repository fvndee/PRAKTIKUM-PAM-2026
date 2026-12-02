package com.example.tugas3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val bagian = intent.getIntExtra("bagian", 0)
        setContent {
            if (bagian > 0) HalamanLatihan(bagian) else LaporKampusApp()
        }
    }
}
