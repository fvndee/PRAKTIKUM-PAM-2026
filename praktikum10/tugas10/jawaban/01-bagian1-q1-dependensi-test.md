# Bagian 1 Q1 - Dependensi `commonTest` dan `:desktopTest`

Ditambahkan di `build.gradle.kts`:

```kotlin
commonTest.dependencies {
    implementation(kotlin("test"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
    implementation("io.insert-koin:koin-test:4.1.1")
    implementation(compose.uiTest)   // perlu @file:OptIn(ExperimentalComposeLibrary::class)
}
val desktopTest by getting {
    dependencies { implementation(compose.desktop.currentOs) }
}
```

Folder dan isinya:

| Folder | Isi |
| --- | --- |
| `commonMain` | kode aplikasi |
| `commonTest` | test untuk semua platform |
| `androidUnitTest` | test yang butuh API Android |

Perintah dan hasil:

```text
./gradlew :desktopTest
BUILD SUCCESSFUL
FormLaporanUiStateTest[desktop]  tests=1  failures=0  errors=0
```

Tidak perlu emulator: test berjalan sebagai JVM biasa. Laporan XML ada di
`build/test-results/desktopTest/`.

Catatan: `compose.uiTest` ditandai eksperimental, jadi build script perlu
`@file:OptIn(org.jetbrains.compose.ExperimentalComposeLibrary::class)`.
