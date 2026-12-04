# Tiket keluar

1. `404` berarti resource tidak ditemukan; biasanya kesalahan alamat atau ID di
sisi client. `500` berarti server gagal memproses request; bukan kesalahan input
client secara langsung.

2. `@Serializable` membuat serializer yang dipakai Ktor untuk mengubah JSON dan
objek Kotlin. Jika server mengirim field tambahan, `ignoreUnknownKeys = true`
mengabaikannya. Tanpa konfigurasi itu, deserialisasi dapat melempar
`SerializationException`.

3. Sealed interface memodelkan satu keadaan yang saling eksklusif: `Memuat`,
`Berhasil`, atau `Gagal`. `when` harus menangani semua kasus saat compile time.
Tiga Boolean bisa menghasilkan kombinasi tidak valid, misalnya loading dan error
bersamaan, serta mudah lupa menangani satu kombinasi.
