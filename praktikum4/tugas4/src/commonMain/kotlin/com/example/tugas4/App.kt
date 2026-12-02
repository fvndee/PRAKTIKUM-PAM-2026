package com.example.tugas4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas4.ui.bagian1.FormLaporanRemember
import com.example.tugas4.ui.bagian1.FormLaporanVariabelBiasa
import com.example.tugas4.ui.bagian1.FormPutarLayar
import com.example.tugas4.ui.bagian1.TigaGayaState

/** Log di layar supaya keluaran `println` ikut terlihat tanpa Logcat. */
object Catatan {
    val baris = mutableStateListOf<String>()
    fun tulis(teks: String) {
        println(teks)
        baris.add(teks)
    }
}

@Composable
fun Tugas4App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Text("Bagian 1 - State dan recomposition", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(12.dp))

                Text("1. variabel biasa + println", style = MaterialTheme.typography.titleMedium)
                FormLaporanVariabelBiasa()
                Spacer(Modifier.height(16.dp))

                Text("2. remember + mutableStateOf", style = MaterialTheme.typography.titleMedium)
                var pakaiRemember by remember { mutableStateOf(true) }
                FormLaporanRemember(pakaiRemember) { pakaiRemember = !pakaiRemember }
                Spacer(Modifier.height(16.dp))

                Text("3. rememberSaveable (uji putar layar)", style = MaterialTheme.typography.titleMedium)
                FormPutarLayar()
                Spacer(Modifier.height(16.dp))

                Text("4. tiga gaya penulisan state yang sama", style = MaterialTheme.typography.titleMedium)
                TigaGayaState()
            }
        }
    }
}
