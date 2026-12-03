# Bagian 3 - Q2: tiga keadaan di layar detail

## Kode (`ui/screens/LayarDetail.kt`)

Layar tidak lagi mencari data. Ia hanya menggambar keadaan yang diberikan:

```kotlin
@Composable
fun LayarDetail(uiState: DetailUiState, onKembali: () -> Unit) {
    ...
    when (uiState) {
        DetailUiState.Memuat -> Row {
            CircularProgressIndicator(modifier = Modifier.width(24.dp))
            Spacer(Modifier.width(12.dp))
            Text("Memuat laporan...")
        }
        DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan.")
        is DetailUiState.Ada -> {
            val laporan = uiState.laporan
            Text("#${laporan.id} ${laporan.judul}")
            Text("Lokasi: ${laporan.lokasi}")
            Text("Status: ${laporan.status}")
            Text("Deskripsi: ${laporan.deskripsi}")
        }
    }
}
```

`when` atas `sealed interface` wajib lengkap, jadi tidak mungkin ada keadaan
yang lupa ditangani.

## Penyambungan (`App.kt`)

```kotlin
composable<RuteDetail> { entry ->
    val rute = entry.toRoute<RuteDetail>()
    val vm: DetailViewModel = viewModel(key = "detail-${rute.id}") {
        DetailViewModel(rute.id)
    }
    val uiState by vm.uiState.collectAsState()
    LayarDetail(uiState = uiState, onKembali = { nav.popBackStack() })
}
```

`key` memakai id supaya dua detail berbeda yang sempat ada di back stack tidak
berbagi ViewModel yang sama. ViewModel hidup selama entri back stack detail itu
ada, jadi memutar layar tidak memuat ulang data.

## Bukti di emulator

| Keadaan | Cara memicu | Bukti |
| --- | --- | --- |
| `Memuat` | ketuk `#7`, potret ~0,5 detik kemudian | `bukti/bagian3-q2-memuat.png` |
| `Ada` | tunggu 1,5 detik, data muncul | `bukti/bagian3-q2-ada.png` |
| `TidakDitemukan` | buka id yang tidak ada (99) | `bukti/bagian3-q2-tidak-ditemukan.png` |

Keadaan `Memuat` terlihat karena `pantau(id)` menunda 1,5 detik sebelum
mengirim data. Tanpa penundaan itu, `stateIn` akan langsung melompat ke
`Ada` dan keadaan `Memuat` tidak akan pernah tampil.

Untuk menguji `TidakDitemukan`, tombol `Uji detail #99` dipasang sementara di
Beranda (memanggil `onBukaDetail(99)`), dipakai memotret layar, lalu dihapus
lagi. Tombol itu tidak ada di kode akhir.

## Kenapa bukan `null`

Dengan `Laporan?`, layar tidak bisa membedakan:

- data belum selesai dimuat -> `null`
- data memang tidak ada -> juga `null`

Hasilnya, selama pemuatan layar akan berteriak "tidak ditemukan" padahal datanya
ada. Tiga keadaan eksplisit menghilangkan ambiguitas itu.
