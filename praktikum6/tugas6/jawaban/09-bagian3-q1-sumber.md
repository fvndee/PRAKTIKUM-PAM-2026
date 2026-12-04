# Bagian 3 Q1 - `Sumber`, `SumberLaporanJaringan`, `keLaporan()`

Kontrak data di `commonMain`:

```kotlin
interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(data: T): T
}
```

`SumberLaporanJaringan` mengimplementasikannya dengan `ApiLaporan`:

```kotlin
override suspend fun semua() = api.semua().map { it.keLaporan() }
override suspend fun ambil(id: Int) = api.satu(id).keLaporan()
override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }
override suspend fun kirim(data: Laporan) =
    api.tambah(LaporanDto(data.id, data.judul, data.deskripsi, 1)).keLaporan()
```

`keLaporan()` menerjemahkan `LaporanDto` (bentuk JSON) menjadi `Laporan` (bentuk
domain) dan mengisi `lokasi` dari `userId`. ViewModel dan layar hanya berurusan
dengan `Sumber<Laporan>`, sehingga sumber bisa diganti (jaringan, database) tanpa
mengubah UI.
