# Bagian 3 Q1 - Izin CAMERA dan `TombolFoto`

Manifest Android:

```xml
<uses-permission android:name="android.permission.CAMERA" />
```

`commonMain/platform/TombolFoto.kt` hanya menyebut kebutuhan:

```kotlin
@Composable
expect fun TombolFoto(onFoto: (ByteArray?) -> Unit)
```

`androidMain/platform/TombolFoto.android.kt`:

```kotlin
val kamera = rememberLauncherForActivityResult(TakePicturePreview()) { bitmap ->
    if (bitmap != null) { /* kompres ke JPEG, kirim ByteArray */ }
}
val izin = rememberLauncherForActivityResult(RequestPermission()) { boleh ->
    ditolak = !boleh
    if (boleh) kamera.launch(null) else onFoto(null)
}
```

Alurnya: cek `checkSelfPermission` -> kalau belum, `RequestPermission` -> kalau
diberi, kamera dibuka lewat `TakePicturePreview` -> hasil dikompres JPEG 70%
menjadi `ByteArray`. Kalau ditolak, `onFoto(null)` dan form tetap bisa dikirim
tanpa foto.

Desktop memakai `actual` yang sama namanya: menampilkan pesan bahwa kamera tidak
ada dan memanggil `onFoto(null)`. Versi palsu untuk uji tersedia lewat
`PengambilFotoPalSu`.
