# Bagian 1 - Q2: lima rute bertipe dan NavHost

## Rute (`nav/Rute.kt`)

```kotlin
@Serializable object RuteBeranda
@Serializable object RuteAsisten
@Serializable object RuteProfil
@Serializable data class RuteDetail(val id: Int)
@Serializable object RuteForm
```

Tiap tujuan adalah kelas, bukan string. Argumen (`id`) jadi properti kelas.
Salah ketik nama rute atau salah tipe argumen ketahuan saat kompilasi,
bukan saat aplikasi sudah jalan.

## NavHost (`App.kt`)

```kotlin
val nav = rememberNavController()
NavHost(navController = nav, startDestination = RuteBeranda) {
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
    composable<RuteAsisten> { LayarAsisten(onKembali = { nav.popBackStack() }) }
    composable<RuteProfil> { LayarProfil(onKembali = { nav.popBackStack() }) }
    composable<RuteForm> {
        LayarForm(onSelesai = { nav.popBackStack() }, onBatal = { nav.popBackStack() })
    }
}
```

Lima layar:

| Rute | Layar | Isi |
| --- | --- | --- |
| `RuteBeranda` | `LayarBeranda` | daftar laporan, tombol ke form/asisten/profil |
| `RuteDetail(id)` | `LayarDetail` | detail satu laporan berdasarkan id |
| `RuteAsisten` | `LayarAsisten` | penghitung (state untuk uji tab) |
| `RuteProfil` | `LayarProfil` | data profil |
| `RuteForm` | `LayarForm` | form laporan baru |

Layar tidak menerima `NavController`. Yang dikirim hanya lambda
(`onBukaDetail`, `onKembali`, `onSelesai`), jadi layar bisa dipakai ulang
tanpa navigasi. `LayarDetail` hanya menerima `id`, bukan objek `Laporan`.

## Bukti

Build `:assembleDebug` berhasil. Uji layar ada di Bagian 1 Q3
(`bukti/bagian1-q3-beranda.png`, `bukti/bagian1-q3-detail-7.png`,
`bukti/bagian1-q3-kembali-beranda.png`).
