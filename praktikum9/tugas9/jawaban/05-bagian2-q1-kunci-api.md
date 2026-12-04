# Bagian 2 Q1 - Kunci API di `local.properties`

Kunci **tidak** ditulis di kode. Alurnya:

1. `local.properties` (sudah ada di `.gitignore`):

   ```properties
   sdk.dir=D\:\\Android\\Sdk
   GEMINI_API_KEY=
   ```

   Berkas contoh untuk anggota kelompok: `local.properties.example`.

2. `build.gradle.kts` membaca key itu saat build, lalu menjadikannya
   `BuildConfig` hanya untuk Android:

   ```kotlin
   val lokal = Properties().apply {
       val f = rootProject.file("local.properties")
       if (f.exists()) f.inputStream().use { load(it) }
   }
   ...
   buildConfigField("String", "GEMINI_API_KEY", "\"${lokal.getProperty("GEMINI_API_KEY", "")}\"")
   ```

3. Android membacanya lewat `BuildConfig.GEMINI_API_KEY`; Desktop memakai
   `System.getenv("GEMINI_API_KEY")` (tidak ikut APK).

Bukti kunci terbaca kosong saat belum diisi (`bukti/bagian2-q1-kunci-terbaca.txt`):

```text
I P9_Q1: kunci kosong=true
```

Dan bukti berkasnya diabaikan git:

```text
praktikum9/tugas9/.gitignore:5:local.properties   local.properties
```

Isi `local.properties` tidak pernah masuk repo, jadi kunci tidak bocor lewat
commit.
