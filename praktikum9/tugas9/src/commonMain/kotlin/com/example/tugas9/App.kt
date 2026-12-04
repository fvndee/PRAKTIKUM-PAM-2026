package com.example.tugas9

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugas9.ai.AsistenLaporan
import com.example.tugas9.ui.AsistenScreen
import com.example.tugas9.ui.AsistenViewModel

@Composable
fun Tugas9App(asisten: AsistenLaporan) {
    val vm: AsistenViewModel = viewModel { AsistenViewModel(asisten) }
    val ui by vm.ui.collectAsState()

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            AsistenScreen(
                ui = ui,
                onMinta = vm::minta,
                onKosongkan = vm::kosongkan,
                modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
            )
        }
    }
}
