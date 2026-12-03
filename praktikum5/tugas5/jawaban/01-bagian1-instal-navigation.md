# Bagian 1 - Q1: memasang Navigation Compose dan plugin serialization

## Perubahan `build.gradle.kts`

Plugin:

```kotlin
plugins {
    kotlin("multiplatform") version "2.4.20"
    id("com.android.application") version "9.1.1"
    id("org.jetbrains.compose") version "1.12.1"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.20"
    kotlin("plugin.serialization") version "2.4.20"
}
```

Dependency di `commonMain`:

```kotlin
commonMain.dependencies {
    implementation(compose.runtime)
    implementation(compose.foundation)
    implementation(compose.material3)
    implementation(compose.ui)
    implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
    implementation("org.jetbrains.androidx.navigation:navigation-compose:2.10.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0")
}
```

## Kenapa dua library

- `navigation-compose` versi JetBrains (bukan `androidx`) dipakai supaya rute dan
  `NavHost` jalan di `commonMain`, jadi Android dan desktop memakai kode yang sama.
- `kotlinx-serialization-json` menyediakan anotasi `@Serializable`. Rute bertipe
  (`@Serializable data class RuteDetail(val id: Int)`) butuh anotasi itu saat
  kompilasi, jadi runtime-nya harus ada di classpath.

## Bukti

`bukti/bagian1-q1-dependency.txt` — keluaran `gradlew :dependencies --configuration debugCompileClasspath`:

```
+--- org.jetbrains.androidx.navigation:navigation-compose:2.10.0
\--- org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0
\--- org.jetbrains.kotlinx:kotlinx-serialization-core:1.13.0 (*)
```

`gradlew :assembleDebug` berhasil setelah dependency ditambahkan.
