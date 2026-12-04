# Bagian 1 Q1 - `import android.content.Context` di commonMain

Dicoba menaruh satu berkas di `commonMain`:

```kotlin
package com.example.tugas8

import android.content.Context

fun uji(context: Context) = context.packageName
```

Perintah: `./gradlew :compileKotlinDesktop`

Pesan error (bukti `bukti/bagian1-q1-error-import.txt`):

```text
e: .../UjiImportAndroid.kt:3:8 Unresolved reference 'android'.
e: .../UjiImportAndroid.kt:5:18 Unresolved reference 'Context'.
e: .../UjiImportAndroid.kt:5:37 Unresolved reference 'packageName'.
```

Artinya `commonMain` dikompilasi untuk **semua** target, termasuk Desktop JVM
yang tidak punya `android.*`. Karena itu kode yang memakai `Context` harus
berada di `androidMain`, dan `commonMain` hanya boleh menyebut kebutuhan lewat
`expect` atau `interface`. Berkas uji lalu dihapus.
