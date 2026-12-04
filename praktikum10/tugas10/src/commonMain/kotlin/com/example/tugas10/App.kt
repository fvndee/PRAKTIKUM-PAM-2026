package com.example.tugas10

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas10.di.dataModule
import com.example.tugas10.di.uiModule
import com.example.tugas10.ui.AsistenScreen
import com.example.tugas10.ui.FormLaporanScreen
import org.koin.compose.KoinApplication

@Composable
fun Tugas10App() {
    KoinApplication(application = { modules(dataModule, uiModule) }) {
        MaterialTheme {
            Surface(modifier = Modifier.fillMaxSize()) {
                Column(
                    Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                ) {
                    Text("Testing, DI, dan Debugging", style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(8.dp))
                    Text("ViewModel diperoleh dengan koinViewModel()")
                    Spacer(Modifier.height(8.dp))
                    FormLaporanScreen()
                    Spacer(Modifier.height(8.dp))
                    AsistenScreen()
                }
            }
        }
    }
}
