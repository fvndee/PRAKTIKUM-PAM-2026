# Bagian 3 - Q1: FormLaporanUiState, FormLaporanViewModel, dan FormLaporanScreen

## 1. Kelas yang dibuat

**`FormLaporanUiState`** (`model/Laporan.kt`): satu data class untuk seluruh state form.

```kotlin
data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val pesan: String? = null,
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && deskripsi.isNotBlank()
}
```

**`FormLaporanViewModel`** (`viewmodel/FormLaporanViewModel.kt`): pemilik state dan aturan bisnis.

```kotlin
class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update { it.copy(judul = teks, pesan = null) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasi = teks, pesan = null) }
    fun ubahDeskripsi(teks: String) = _uiState.update { it.copy(deskripsi = teks, pesan = null) }
    fun kosongkan() { _uiState.value = FormLaporanUiState() }
    fun kirim() { /* validasi bisaKirim, lalu simpan lewat PenyimpananLaporan */ }
}
```

**`FormLaporanScreen`** (`ui/screens/FormLaporanScreen.kt`): hanya membaca `uiState` dan meneruskan aksi.

```kotlin
val state by vm.uiState.collectAsState()
KolomTeks("Judul", state.judul, onValueChange = vm::ubahJudul)
Button(onClick = vm::kirim, enabled = state.bisaKirim) { Text("Kirim") }
```

## 2. Uji rotasi di emulator

Langkah:
1. Isi form: Judul `AC`, Lokasi `Lab`, Deskripsi `tidak`.
2. Putar layar ke landscape, lalu kembali ke portrait.

Hasil:
- Sebelum rotasi: `bukti/bagian3-q1-rotasi-sebelum.png`
- Sesudah rotasi: `bukti/bagian3-q1-rotasi-sesudah.png`

Isi form tetap sama. `FormLaporanViewModel` bertahan saat konfigurasi berubah
karena dibuat lewat `viewModel { }`, sehingga state tidak hilang seperti yang terjadi
pada `remember` biasa.
