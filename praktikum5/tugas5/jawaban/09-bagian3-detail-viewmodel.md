# Bagian 3 - Q1: `DetailUiState` dan `DetailViewModel`

## Masalah

Versi sebelumnya di `LayarDetail`:

```kotlin
val daftar by PenyimpananLaporan.laporan.collectAsState()
val laporan = daftar.find { it.id == id }
if (laporan == null) Text("Laporan #$id tidak ditemukan.")
```

Dua kelemahan:

1. Layar membaca sumber data langsung, jadi aturan "bagaimana memuat" ada di UI.
2. `Laporan?` menyatukan dua keadaan yang berbeda: **sedang memuat** dan
   **memang tidak ada**. Selama pemuatan, layar langsung berkata "tidak ditemukan",
   yang salah.

## Tiga keadaan (`viewmodel/DetailViewModel.kt`)

```kotlin
sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data object TidakDitemukan : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
}
```

`sealed interface` membuat `when` wajib lengkap: menambah keadaan keempat nanti
akan menghasilkan galat kompilasi di setiap layar yang memakainya.

## ViewModel

```kotlin
class DetailViewModel(private val id: Int) : ViewModel() {
    val uiState: StateFlow<DetailUiState> =
        PenyimpananLaporan.pantau(id)
            .map { laporan ->
                if (laporan == null) DetailUiState.TidakDitemukan else DetailUiState.Ada(laporan)
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = DetailUiState.Memuat,
            )
}
```

- Id masuk lewat konstruktor, bukan lewat `Intent` atau variabel global.
- `pantau(id)` adalah aliran dari sumber data; `delay(1500)` di dalamnya meniru
  panggilan jaringan supaya keadaan `Memuat` benar-benar bisa terlihat.
- `stateIn(..., initialValue = Memuat)` memberi layar keadaan awal yang pasti.
- `WhileSubscribed(5_000)` menghentikan pengumpulan lima detik setelah layar
  tidak lagi mendengarkan, supaya tidak ada pekerjaan sia-sia saat pengguna
  sudah pindah layar.

`uiState` bertipe `StateFlow`, jadi layar hanya bisa membaca; tidak ada jalan
bagi UI untuk menulis keadaan sendiri.
