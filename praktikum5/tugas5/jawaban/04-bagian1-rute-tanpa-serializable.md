# Bagian 1 - Q4: hapus `@Serializable` dari `RuteProfil`, catat akibatnya, lalu kembalikan

## Percobaan

`nav/Rute.kt` diubah sementara:

```kotlin
@Serializable
object RuteBeranda

@Serializable
object RuteAsisten

object RuteProfil          // <-- anotasi dihapus

@Serializable
data class RuteDetail(val id: Int)

@Serializable
object RuteForm
```

Lalu `gradlew :compileDebugKotlinAndroid --rerun-tasks`.

## Hasil

**Kompilasi tetap berhasil.** Tidak ada galat kompilasi. Ini yang mengecoh:
Kotlin hanya perlu melihat kelasnya, sedangkan pencarian serializer terjadi
saat runtime.

Saat aplikasi dijalankan, langsung mati dengan:

```
kotlinx.serialization.SerializationException: Serializer for class 'RuteProfil' is not found.
Please ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.
    at kotlinx.serialization.internal.Platform_commonKt.serializerNotRegistered(Platform.common.kt:90)
    at androidx.navigation.NavDestinationBuilder.<init>(NavDestinationBuilder.android.kt:66)
    at androidx.navigation.compose.ComposeNavigatorDestinationBuilder.<init>(ComposeNavigatorDestinationBuilder.kt:96)
    at androidx.navigation.compose.NavGraphBuilderKt.composable(NavGraphBuilder.kt:265)
    at com.example.tugas5.ComposableSingletons$AppKt.lambda__754155838$lambda$0$1$0(App.kt:267)
    at androidx.navigation.compose.NavHostKt.NavHost(NavHost.kt:1152)
```

Bukti lengkap: `bukti/bagian1-q4-logcat-tanpa-serializable.txt`.

## Kenapa crash di awal, bukan saat membuka Profil

`NavHost` membangun seluruh grafik tujuan saat komposisi pertama. Setiap
`composable<T>()` langsung meminta serializer `T` untuk menyiapkan entri
back stack. Jadi satu rute tanpa `@Serializable` membuat aplikasi gagal
sebelum layar pertama tampil — bukan hanya saat tab itu dibuka.

## Setelah dikembalikan

Anotasi dipasang lagi:

```kotlin
@Serializable
object RuteProfil
```

Build ulang, pasang, buka tab Profil: layar tampil normal.
Bukti: `bukti/bagian1-q4-profil-setelah-diperbaiki.png`.

## Ringkasan

- Rute bertipe butuh `@Serializable` **dan** plugin serialization.
- Tanpa anotasi: kompilasi lolos, aplikasi crash saat start.
- Karena itu pesan galatnya bukan dari compiler Kotlin, melainkan
  `SerializationException` di Logcat.
