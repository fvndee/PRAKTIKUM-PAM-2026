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
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas4.ui.screens.ProfileScreen
import com.example.tugas4.viewmodel.ProfileViewModel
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
import com.example.tugas4.ui.bagian2.DuaKolomSalah
import com.example.tugas4.ui.bagian2.FormDenganKosongkan
import com.example.tugas4.ui.bagian2.FormHoisting
import com.example.tugas4.ui.screens.LaporKampusApp

/** Log di layar supaya keluaran `println` ikut terlihat tanpa Logcat. */
object Catatan {
    val baris = mutableStateListOf<String>()
    fun tulis(teks: String) {
        println(teks)
        baris.add(teks)
    }
}

@Composable
fun Tugas4App(bagian: Int = 0) {
    val profileVm: ProfileViewModel = viewModel { ProfileViewModel() }
    val profileState by profileVm.uiState.collectAsState()
    MaterialTheme(
        colorScheme = if (bagian == 4 && profileState.darkMode) darkColorScheme() else lightColorScheme(),
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                when (bagian) {
                    1 -> Bagian1()
                    2 -> Bagian2()
                    3 -> {
                        Text("Bagian 3 - ViewModel dan MVVM", style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(12.dp))
                        LaporKampusApp()
                    }
                    4 -> ProfileScreen(
                        state = profileState,
                        onEdit = profileVm::mulaiEdit,
                        onSave = profileVm::simpanEdit,
                        onCancel = profileVm::batalEdit,
                        onDarkModeChange = profileVm::ubahDarkMode,
                    )
                    else -> {
                        Bagian1()
                        Spacer(Modifier.height(28.dp))
                        Bagian2()
                    }
                }
            }
        }
    }
}

@Composable
private fun Bagian1() {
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

@Composable
private fun Bagian2() {
    Text("Bagian 2 - State turun, event naik", style = MaterialTheme.typography.titleLarge)
    Spacer(Modifier.height(12.dp))

    Text("1. KolomTeks stateless untuk judul, lokasi, deskripsi",
        style = MaterialTheme.typography.titleMedium)
    FormHoisting()
    Spacer(Modifier.height(20.dp))

    Text("2. Tambahkan tombol Kosongkan di FormLaporan",
        style = MaterialTheme.typography.titleMedium)
    FormDenganKosongkan()
    Spacer(Modifier.height(20.dp))

    Text("3. Ulangi kesalahan umum, tangkap hasilnya, lalu perbaiki",
        style = MaterialTheme.typography.titleMedium)
    DuaKolomSalah()
}
