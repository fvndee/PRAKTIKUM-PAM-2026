package com.example.tugas5

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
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
import com.example.tugas5.viewmodel.DetailViewModel
import kotlin.reflect.KClass

/** Satu tab menu bawah: nama, rute tujuan, dan kelas rute untuk menandai tab aktif. */
private data class Tab(val nama: String, val rute: Any, val kelas: KClass<*>)

private val TAB = listOf(
    Tab("Beranda", RuteBeranda, RuteBeranda::class),
    Tab("Asisten", RuteAsisten, RuteAsisten::class),
    Tab("Profil", RuteProfil, RuteProfil::class),
)

/**
 * Pindah tab tanpa menumpuk entri. Tab lama dibuang sampai start destination
 * tapi keadaannya disimpan, lalu dipulihkan saat tab itu dibuka lagi.
 */
private fun NavHostController.pindahTab(rute: Any) {
    navigate(rute) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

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
            val masuk by nav.currentBackStackEntryAsState()
            val tujuan = masuk?.destination
            val tabAktif = TAB.firstOrNull { tujuan?.hasRoute(it.kelas) == true }
            BackHandler(enabled = tujuan?.hasRoute(RuteForm::class) == true) {
                if (nav.previousBackStackEntry != null) nav.popBackStack()
            }

            Scaffold(
                bottomBar = {
                    if (tabAktif != null) {
                        NavigationBar {
                            TAB.forEach { tab ->
                                NavigationBarItem(
                                    selected = tab == tabAktif,
                                    onClick = { nav.pindahTab(tab.rute) },
                                    icon = { Text(tab.nama.take(1)) },
                                    label = { Text(tab.nama) },
                                )
                            }
                        }
                    }
                },
            ) { padding ->
                NavHost(
                    navController = nav,
                    startDestination = RuteBeranda,
                    modifier = Modifier
                        .padding(padding)
                        .windowInsetsPadding(WindowInsets.safeDrawing),
                ) {
                    composable<RuteBeranda> {
                        LayarBeranda(
                            daftar = daftar,
                            onBukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                            onBukaForm = { nav.navigate(RuteForm) },
                        )
                    }
                    composable<RuteDetail> { entry ->
                        val rute = entry.toRoute<RuteDetail>()
                        // ViewModel milik entri back stack ini: hidup selama detail terbuka.
                        val vm: DetailViewModel = viewModel(key = "detail-${rute.id}") {
                            DetailViewModel(rute.id)
                        }
                        val uiState by vm.uiState.collectAsState()
                        LayarDetail(
                            uiState = uiState,
                            onKembali = { nav.popBackStack() },
                        )
                    }
                    composable<RuteAsisten> {
                        LayarAsisten()
                    }
                    composable<RuteProfil> {
                        LayarProfil()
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
}
