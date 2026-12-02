# Bagian 2 - Q1: `KolomTeks` stateless untuk judul, lokasi, deskripsi

## Kode

`ui/components/KolomTeks.kt` — komponen tanpa state:

```kotlin
@Composable
fun KolomTeks(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
    )
}
```

`ui/bagian2/FormHoisting.kt` — satu-satunya pemilik state:

```kotlin
var judul by remember { mutableStateOf("") }
var lokasi by remember { mutableStateOf("") }
var deskripsi by remember { mutableStateOf("") }

KolomTeks("Judul", judul) { judul = it }
KolomTeks("Lokasi", lokasi) { lokasi = it }
KolomTeks("Deskripsi", deskripsi) { deskripsi = it }
Text("Pratinjau: $judul di $lokasi - $deskripsi")
```

## Hasil

Isi tiga kolom, baris pratinjau ikut berubah:
`Pratinjau: AC di Lab - tidak` (bukti `bukti/bagian2-q1-kolom-teks-stateless.png`).

Satu composable dipakai tiga kali dengan `label` berbeda. Karena `KolomTeks` tidak menyimpan
state sendiri, tidak ada isi yang tercampur: setiap instance hanya menggambar `value` yang
diberikan parent dan mengirim ketikan lewat `onValueChange`. FormLaporan memegang satu sumber
kebenaran, jadi pratinjau dan tombol kirim membaca nilai yang sama.

Ini yang disebut *state turun lewat parameter, event naik lewat lambda*; komponennya jadi
mudah dipakai ulang dan mudah diuji karena tidak punya state tersembunyi.
