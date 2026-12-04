# Bagian 2 Q4 - Satu UI test dengan `runComposeUiTest`

Test `commonTest/ui/FormLaporanUiTest.kt`:

```kotlin
@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {
    @Test
    fun kirimAktifSetelahFormDiisi() = runComposeUiTest {
        setContent { FormLaporanScreen(vm = FormLaporanViewModel(SumberUji())) }

        onNodeWithTag("tombolKirim").assertIsNotEnabled()
        onNodeWithTag("kolomJudul").performTextInput("AC mati")
        onNodeWithTag("kolomLokasi").performTextInput("GKU 1 R201")
        onNodeWithTag("tombolKirim").assertIsEnabled()
    }
}
```

Pola **cari, lakukan, periksa**:

| Langkah | Fungsi yang dipakai |
| --- | --- |
| Cari node | `onNodeWithTag("tombolKirim")` |
| Lakukan aksi | `performTextInput("AC mati")` |
| Periksa | `assertIsNotEnabled()` lalu `assertIsEnabled()` |

Tombol dan kolom diberi `Modifier.testTag(...)` supaya test tidak bergantung
pada teks tombol yang bisa berubah.

Layar diberi ViewModel dengan `SumberUji`: tidak ada jaringan dan tidak perlu
Koin. Composable diuji, tetapi logika tetap di ViewModel; UI test hanya
memeriksa apa yang tampil.

Hasil `:desktopTest`: `FormLaporanUiTest tests=1 fail=0`.
