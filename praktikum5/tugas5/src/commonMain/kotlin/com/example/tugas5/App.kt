package com.example.tugas5

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.tugas5.data.PenyimpananLaporan
import com.example.tugas5.nav.RuteAsisten
import com.example.tugas5.nav.RuteBeranda
import com.example.tugas5.nav.RuteDetail
import com.example.tugas5.nav.RuteForm
import com.example.tugas5.nav.RuteProfil
import com.example.tugas5.ui.screens.LayarAsisten
import com.example.tugas5.ui.screens.LayarBeranda
import com.example.tugas5.ui.screens.LayarDetail
import com.example.tugas5.ui.screens.LayarForm
import com.example.tugas5.ui.screens.LayarProfil

/**
 * Satu NavHost untuk lima tujuan. Layar tidak menerima NavController;
 * ia menerima lambda, jadi tidak terikat pada navigasi.
 */
@Composable
fun Tugas5App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            val nav = rememberNavController()
            val daftar by PenyimpananLaporan.laporan.collectAsState()

            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
            ) {
                composable<RuteBeranda> {
                    LayarBeranda(
                        daftar = daftar,
                        onBukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        onBukaForm = { nav.navigate(RuteForm) },
                        onBukaAsisten = { nav.navigate(RuteAsisten) },
                        onBukaProfil = { nav.navigate(RuteProfil) },
                    )
                }
                composable<RuteDetail> { entry ->
                    val rute = entry.toRoute<RuteDetail>()
                    LayarDetail(id = rute.id, onKembali = { nav.popBackStack() })
                }
                composable<RuteAsisten> {
                    LayarAsisten(onKembali = { nav.popBackStack() })
                }
                composable<RuteProfil> {
                    LayarProfil(onKembali = { nav.popBackStack() })
                }
                composable<RuteForm> {
                    LayarForm(
                        onSelesai = { nav.popBackStack() },
                        onBatal = { nav.popBackStack() },
                    )
                }
            }
        }
    }
}
