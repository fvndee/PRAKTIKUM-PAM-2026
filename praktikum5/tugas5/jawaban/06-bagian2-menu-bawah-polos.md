# Bagian 2 - Q2: menu bawah dengan `nav.navigate` polos, hitung tombol Back

## Kode (`App.kt`)

Menu bawah hanya tampil di tiga tab. Layar lain (Detail, Form) menyembunyikannya.

```kotlin
val masuk by nav.currentBackStackEntryAsState()
val tujuan = masuk?.destination
val tabAktif = TAB.firstOrNull { tujuan?.hasRoute(it.kelas) == true }

Scaffold(
    bottomBar = {
        if (tabAktif != null) {
            NavigationBar {
                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = tab == tabAktif,
                        onClick = { nav.navigate(tab.rute) },   // polos: tanpa opsi apa pun
                        icon = { Text(tab.nama.take(1)) },
                        label = { Text(tab.nama) },
                    )
                }
            }
        }
    },
) { padding -> NavHost(...) }
```

`TAB` berisi `RuteBeranda`, `RuteAsisten`, `RuteProfil`. Isi back stack
dibaca dari `currentBackStackEntryAsState()`, jadi tidak ada state tab terpisah
yang bisa berbeda dengan layar sebenarnya.

## Hasil: jumlah Back untuk keluar

Urutan: mulai di Beranda, ketuk `Asisten`, ketuk `Profil`.

Back stack menjadi:

```
[Beranda, Asisten, Profil]
```

| Tekanan Back | Yang tampil | Bukti |
| --- | --- | --- |
| ke-1 | Asisten | `bukti/bagian2-q2-back1-asisten.png` |
| ke-2 | Beranda | `bukti/bagian2-q2-back2-beranda.png` |
| ke-3 | aplikasi keluar | `bukti/bagian2-q2-back3-keluar.txt` |

Butuh **tiga** tekanan Back untuk keluar dari aplikasi, padahal pengguna hanya
merasa berpindah tab dua kali. Ini akibat `nav.navigate` polos: setiap ketukan
menambah entri baru, tab lama tidak dibuang, dan menekan Back berarti mengunjungi
ulang tab-tab itu satu per satu.

- `bukti/bagian2-q2-tab-beranda.png`
- `bukti/bagian2-q2-tab-asisten.png`
- `bukti/bagian2-q2-tab-profil.png`

Q3 memperbaiki ini dengan `popUpTo(startDestination) { saveState = true }`,
`launchSingleTop`, dan `restoreState = true`.
