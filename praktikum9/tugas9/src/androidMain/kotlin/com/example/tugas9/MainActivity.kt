package com.example.tugas9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tugas9.ai.AsistenGemini
import com.example.tugas9.ai.AsistenPalsu
import io.ktor.client.engine.okhttp.OkHttp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val kunci = BuildConfig.GEMINI_API_KEY
        // Tanpa kunci, layar tetap jalan dengan versi palsu.
        val asisten = if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(kunci, OkHttp.create())

        setContent { Tugas9App(asisten) }
    }
}
