# Bagian 4 - Profile App dengan ViewModel

Profile App melanjutkan pola MVVM dari Bagian 3.

## `ProfileUiState`

`ProfileUiState` menyimpan satu keadaan layar:

- `nama`, `email`, `bio`
- `sedangEdit`
- `darkMode`

UI tidak menyimpan data profil utama sendiri.

## `ProfileViewModel`

`ProfileViewModel` memiliki `MutableStateFlow` private dan mengekspos
`StateFlow` read-only. Event UI diteruskan sebagai fungsi:

- `mulaiEdit()`
- `simpanEdit(nama, email, bio)`
- `batalEdit()`
- `ubahDarkMode(aktif)`

Aturan perubahan state berada di ViewModel, bukan di composable.

## Edit profil dan state hoisting

`ProfileScreen` menerima `ProfileUiState` dan callback event. Saat mode edit,
field sementara di-hoist pada `ProfileEditor`, lalu dikirim ke ViewModel saat
`Simpan` ditekan. Setelah tersimpan, UI kembali ke mode tampilan dan menampilkan
nilai terbaru dari `StateFlow`.

## Dark mode

Switch dark mode memanggil `ubahDarkMode`. `Tugas4App` mengumpulkan state
ViewModel dan memilih `darkColorScheme()` atau `lightColorScheme()`. Perubahan
tema langsung terlihat tanpa mengubah state UI secara manual.

Dark mode bertahan selama `ProfileViewModel` masih hidup. Belum memakai
DataStore; DataStore baru diperlukan jika preferensi harus bertahan setelah
proses aplikasi dihentikan.
