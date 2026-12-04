# Bagian 2 Q3 - Cocokkan nama model dan field dengan dokumentasi

Yang dicek terhadap dokumentasi Gemini (`ai.google.dev`, halaman *structured
output* dan *generateContent*):

| Yang dipakai kode | Nilai | Catatan |
| --- | --- | --- |
| Endpoint | `POST /v1beta/models/{model}:generateContent` | versi API di path |
| Model | `gemini-2.5-flash` | nama model harus persis; dicek di halaman model |
| `responseMimeType` | `application/json` | memaksa keluaran JSON, bukan kalimat |
| `responseSchema` | objek skema | tipe `OBJECT`, `STRING`, `enum` |
| `required` | `["kategori","gedung","urgensi"]` | `alasan` opsional |
| Isi `contents` | `[{ parts: [{ text }] }]` | prompt dikirim sebagai teks |
| Pembacaan hasil | `candidates[0].content.parts[0].text` | `text` masih JSON, di-decode lagi |

Hal yang mudah berubah dan perlu dicek ulang sebelum rilis:

- **nama model** (versi baru muncul dan versi lama bisa dipensiunkan),
- **versi API** di path (`v1beta` vs `v1`),
- dukungan `responseSchema` untuk tipe tertentu.

Karena itu nama model dijadikan parameter `AsistenGemini(model = ...)`, supaya
mengganti model cukup satu argumen di titik masuk, bukan menyunting banyak
tempat.
