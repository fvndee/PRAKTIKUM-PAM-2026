# Bagian 3 - Q4: kenapa rute string `"detail/abc"` gagal

## Percobaan

Tombol uji sementara di Beranda menjalankan:

```kotlin
nav.navigate("detail/abc")
```

Saat ditekan, aplikasi langsung mati. Layar kembali ke launcher, dan logcat
mencatat (`bukti/bagian3-q4-crash-log.txt`):

```
java.lang.IllegalArgumentException: Navigation destination that matches route
detail/abc cannot be found in the navigation graph
ComposeNavGraph(0x0) startDestination={Destination(0x4a05311a)
route=com.example.tugas5.nav.RuteBeranda}
    at androidx.navigation.internal.NavControllerImpl.navigate$navigation_runtime(NavControllerImpl.kt:1560)
    at androidx.navigation.NavController.navigate(NavController.android.kt:1035)
    at com.example.tugas5.ComposableSingletons$AppKt... (App.kt:108)
    at androidx.compose.foundation.AbstractClickableNode.performClick(Clickable.kt:1701)
```

## Kenapa

Rute di aplikasi ini dideklarasikan sebagai objek bertipe:

```kotlin
@Serializable data class RuteDetail(val id: Int) : Any()
```

Alamat yang dikenali NavHost berasal dari kelas itu, yaitu pola
`com.example.tugas5.nav.RuteDetail/{id}`. String `"detail/abc"` bukan alamat
apa pun di graf, jadi `NavController` tidak punya tujuan yang cocok.

Dan tidak ada tujuan cadangan: `navigate` dengan string yang tidak dikenali
melempar `IllegalArgumentException`, bukan diam-diam mengabaikan permintaan.
Karena lemparan itu terjadi di dalam penangan klik Compose dan tidak ditangkap
siapa pun, proses aplikasi berhenti.

Perhatikan juga dua kesalahan yang menumpuk di string itu:

1. `"detail/abc"` tidak pernah cocok dengan pola yang dibuat kelas `RuteDetail`,
   terlepas dari isi argumennya.
2. `abc` bukan `Int`. Kalau polanya sampai cocok, penguraian argumen tetap gagal.

## Kenapa rute bertipe mencegahnya

Dengan API bertipe, pemanggilan yang sama ditulis:

```kotlin
nav.navigate(RuteDetail(id))
```

Di sini `id` wajib `Int`. Menulis `RuteDetail("abc")` tidak akan lolos
kompilasi, jadi kesalahan tipe tidak pernah sampai ke perangkat. Alamat tujuan
juga dibuat dari kelasnya, bukan dari string yang diketik tangan, jadi tidak ada
kemungkinan salah ketik nama rute.

Memakai `nav.navigate("...")` dengan string mentah melewati semua pemeriksaan
itu: kompilator tidak tahu apa-apa tentang isi string, sehingga kesalahan baru
muncul saat tombol ditekan, di tangan pengguna.

## Catatan

Tombol `Uji rute string` hanya alat uji. Ia dipasang di `composable<RuteBeranda>`
di `App.kt`, dipakai memicu kegagalan, lalu dihapus. Kode akhir tidak memuatnya
dan `:assembleDebug` berhasil setelah penghapusan.
