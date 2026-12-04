# Bagian 2 Q2 - Ktor dan izin INTERNET

Kode pemanggil server ada di `commonMain`, sedangkan mesin jaringan dipilih per
platform:

| Source set | Dependency | Engine |
| --- | --- | --- |
| `commonMain` | `ktor-client-core`, `content-negotiation`, `serialization-kotlinx-json`, `logging` | tidak ada; hanya API |
| `androidMain` | `ktor-client-okhttp` | OkHttp |
| `desktopMain` | `ktor-client-cio` | CIO |

Izin di `src/androidMain/AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Tanpa izin itu, request Android gagal sebelum keluar perangkat (`Permission
denied, missing INTERNET permission`). Tanpa engine di source set platform,
build gagal dengan `No client engine found`.
